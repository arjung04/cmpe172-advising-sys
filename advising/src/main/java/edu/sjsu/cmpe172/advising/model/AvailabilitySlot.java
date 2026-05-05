package edu.sjsu.cmpe172.advising.model;

public class AvailabilitySlot {

    private Long slotId;
    private Long advisorId;
    private String advisorName;
    private String department;
    private String startTime;
    private String endTime;
    private boolean available;

    public AvailabilitySlot() {}

    public Long getSlotId()                      { return slotId; }
    public void setSlotId(Long v)                { this.slotId = v; }

    public Long getAdvisorId()                   { return advisorId; }
    public void setAdvisorId(Long v)             { this.advisorId = v; }

    public String getAdvisorName()               { return advisorName; }
    public void setAdvisorName(String v)         { this.advisorName = v; }

    public String getDepartment()                { return department; }
    public void setDepartment(String v)          { this.department = v; }

    public String getStartTime()                 { return startTime; }
    public void setStartTime(String v)           { this.startTime = v; }

    public String getEndTime()                   { return endTime; }
    public void setEndTime(String v)             { this.endTime = v; }

    public boolean isAvailable()                 { return available; }
    public void setAvailable(boolean v)          { this.available = v; }
}
