package com.incidentreport.incident_report.dto;
import jakarta.validation.constraints.NotBlank;

public class IncidentRequestDTO {

    @NotBlank(message = "El titulo es obligatorio")
    private String title;

    @NotBlank(message = "La descripcion es obligatoria")
    private String description;

    @NotBlank(message = "La severidad es obligatoria")
    private String severity;

    @NotBlank(message = "La ubicacion es obligatoria")
    private String location;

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
}
