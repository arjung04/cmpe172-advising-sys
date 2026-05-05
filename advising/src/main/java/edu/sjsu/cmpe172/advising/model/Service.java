package edu.sjsu.cmpe172.advising.model;

public class Service {

    private Long serviceId;
    private String name;
    private String description;
    private int durationMin;

    public Service() {}

    public Long getServiceId()                   { return serviceId; }
    public void setServiceId(Long v)             { this.serviceId = v; }

    public String getName()                      { return name; }
    public void setName(String v)                { this.name = v; }

    public String getDescription()               { return description; }
    public void setDescription(String v)         { this.description = v; }

    public int getDurationMin()                  { return durationMin; }
    public void setDurationMin(int v)            { this.durationMin = v; }
}
