package com.incidentreport.incident_report.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "incidents")

public class Incident{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long Id;

    @NotBlank(message = "El titulo es obligatorio")
    private String title;

    @NotBlank(message = "La descipcion es obligatoria")
    private String description;

    @NotBlank(message = "La severidad es obligatoria")
    private String severity;

    @NotBlank(message = "La localizacion es obligatoria")
    private String location;

    private LocalDateTime createdAt;

    public Incident(){
        this.createdAt = LocalDateTime.now();
    }
    public Incident(String title, String description, String severity, String location){
        this.title = title;
        this.description = description;
        this.severity = severity;
        this.location = location;
        this.createdAt = LocalDateTime.now();

    }

    public Long getId() {
        return Id;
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

    public void setId(Long id) {
        Id = id;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setSeverity(String severity) {
        this.severity = severity;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }


}