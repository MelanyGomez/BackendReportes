package com.incidentreport.incident_report.dto;

import java.time.LocalDateTime;

public class IncidentResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String severity;
    private String location;
    private LocalDateTime createdAt;

    public IncidentResponseDTO(){

    }
    public IncidentResponseDTO(
            Long id,
            String title,
            String description,
            String severity,
            String location,
            LocalDateTime createdAt
    ){
        this.id = id;
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.location = location;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getSeverity() {
        return severity;
    }

    public String getLocation() {
        return location;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
