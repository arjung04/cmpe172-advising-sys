package edu.sjsu.cmpe172.advising.controller;

import edu.sjsu.cmpe172.advising.service.AppointmentService;
import edu.sjsu.cmpe172.advising.model.Appointment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Page Controller for appointment booking, confirmation, and listing.
 *
 * Endpoints:
 *   GET  /book?slotId=X          → show booking form
 *   POST /book                   → submit booking → redirect to confirmation
 *   GET  /confirmation/{id}      → confirmation page
 *   GET  /appointments           → list all appointments
 */
@Controller
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    /** GET /book?slotId=X → show booking form pre-filled with slot details */
    @GetMapping("/book")
    public String bookForm(@RequestParam Long slotId, Model model) {
        model.addAttribute("slot",     service.getSlot(slotId));
        model.addAttribute("services", service.getServices());
        return "book";
    }

    /**
     * POST /book → process the booking.
     * Hard-coded studentId=1 for M3 (no login system yet).
     * Redirects to confirmation page after success.
     */
    @PostMapping("/book")
    public String bookSubmit(@RequestParam Long slotId,
                             @RequestParam Long serviceId,
                             Model model) {
        try {
            // studentId=1 is the seeded demo student (Bob Student)
            Appointment appt = service.bookAppointment(1L, slotId, serviceId);
            return "redirect:/confirmation/" + appt.getAppointmentId();
        } catch (IllegalStateException e) {
            // Slot was already taken
            model.addAttribute("error", e.getMessage());
            model.addAttribute("slot",     service.getSlot(slotId));
            model.addAttribute("services", service.getServices());
            return "book";
        }
    }

    /** GET /confirmation/{id} → show confirmation page */
    @GetMapping("/confirmation/{id}")
    public String confirmation(@PathVariable Long id, Model model) {
        model.addAttribute("appointment", service.getAppointment(id));
        return "confirmation";
    }

    /** GET /appointments → list all appointments */
    @GetMapping("/appointments")
    public String listAppointments(Model model) {
        model.addAttribute("appointments", service.getAllAppointments());
        return "appointments";
    }
}
