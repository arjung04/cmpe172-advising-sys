package edu.sjsu.cmpe172.advising.service;

import edu.sjsu.cmpe172.advising.model.Appointment;
import edu.sjsu.cmpe172.advising.model.AvailabilitySlot;
import edu.sjsu.cmpe172.advising.model.Service;
import edu.sjsu.cmpe172.advising.repository.AppointmentRepository;
import edu.sjsu.cmpe172.advising.repository.ServiceRepository;
import edu.sjsu.cmpe172.advising.repository.SlotRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@org.springframework.stereotype.Service
public class AppointmentService {

    private static final Logger log = LoggerFactory.getLogger(AppointmentService.class);

    private final SlotRepository        slotRepo;
    private final AppointmentRepository apptRepo;
    private final ServiceRepository     serviceRepo;
    private final NotificationClient    notificationClient;
    private final BookingMetrics        metrics;

    public AppointmentService(SlotRepository slotRepo,
                              AppointmentRepository apptRepo,
                              ServiceRepository serviceRepo,
                              NotificationClient notificationClient,
                              BookingMetrics metrics) {
        this.slotRepo           = slotRepo;
        this.apptRepo           = apptRepo;
        this.serviceRepo        = serviceRepo;
        this.notificationClient = notificationClient;
        this.metrics            = metrics;
    }

    public List<AvailabilitySlot> getAvailableSlots() {
        return slotRepo.findAvailable();
    }

    public List<Service> getServices() {
        return serviceRepo.findAll();
    }

    public AvailabilitySlot getSlot(Long slotId) {
        return slotRepo.findById(slotId);
    }

    public Service getService(Long serviceId) {
        return serviceRepo.findById(serviceId);
    }

    /**
     * Book an appointment - protected against double-booking via:
     *   (1) @Transactional with SERIALIZABLE isolation
     *   (2) availability re-check inside the transaction
     *   (3) UNIQUE constraint on slot_id (database-level safety net)
     */
    @Transactional(isolation = Isolation.SERIALIZABLE, rollbackFor = Exception.class)
    public Appointment bookAppointment(Long studentId, Long slotId, Long serviceId) {
        log.info("Booking attempt: studentId={} slotId={} serviceId={}",
                studentId, slotId, serviceId);

        AvailabilitySlot slot = slotRepo.findById(slotId);
        if (!slot.isAvailable()) {
            metrics.recordFailedBooking();
            log.warn("Double-booking attempt rejected for slotId={}", slotId);
            throw new IllegalStateException("Slot " + slotId + " is no longer available.");
        }

        Long newId = apptRepo.save(studentId, slotId, serviceId);
        slotRepo.markUnavailable(slotId);
        metrics.recordBooking();
        log.info("Appointment created: id={}", newId);

        Appointment appt = apptRepo.findById(newId);

        // Distribution boundary - notification failure does NOT roll back booking
        try {
            String confirmationId = notificationClient.sendConfirmation(
                    appt.getStudentName(),
                    appt.getAdvisorName(),
                    appt.getStartTime(),
                    appt.getServiceName()
            );
            log.info("Notification confirmation: {}", confirmationId);
        } catch (Exception e) {
            log.warn("Notification service failed for appointmentId={}: {}",
                    appt.getAppointmentId(), e.getMessage());
        }

        return appt;
    }

    public List<Appointment> getAllAppointments() {
        return apptRepo.findAll();
    }

    public Appointment getAppointment(Long id) {
        return apptRepo.findById(id);
    }
}