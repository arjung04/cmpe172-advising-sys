package edu.sjsu.cmpe172.advising.model;

public class Appointment {

    private Long appointmentId;
    private Long studentId;
    private Long slotId;
    private Long serviceId;
    private String status;
    private String bookedAt;

    // joined display fields
    private String studentName;
    private String advisorName;
    private String startTime;
    private String endTime;
    private String serviceName;

    public Appointment() {}

    public Long getAppointmentId()               { return appointmentId; }
    public void setAppointmentId(Long v)         { this.appointmentId = v; }

    public Long getStudentId()                   { return studentId; }
    public void setStudentId(Long v)             { this.studentId = v; }

    public Long getSlotId()                      { return slotId; }
    public void setSlotId(Long v)                { this.slotId = v; }

    public Long getServiceId()                   { return serviceId; }
    public void setServiceId(Long v)             { this.serviceId = v; }

    public String getStatus()                    { return status; }
    public void setStatus(String v)              { this.status = v; }

    public String getBookedAt()                  { return bookedAt; }
    public void setBookedAt(String v)            { this.bookedAt = v; }

    public String getStudentName()               { return studentName; }
    public void setStudentName(String v)         { this.studentName = v; }

    public String getAdvisorName()               { return advisorName; }
    public void setAdvisorName(String v)         { this.advisorName = v; }

    public String getStartTime()                 { return startTime; }
    public void setStartTime(String v)           { this.startTime = v; }

    public String getEndTime()                   { return endTime; }
    public void setEndTime(String v)             { this.endTime = v; }

    public String getServiceName()               { return serviceName; }
    public void setServiceName(String v)         { this.serviceName = v; }
}
