package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.dto.IncidentResponseDTO;
import com.incidentreport.incident_report.dto.IncidentRequestDTO;
import com.incidentreport.incident_report.entity.Incident;

public class IncidentMapper {
    public static Incident toEntity(IncidentRequestDTO dto) {
        Incident incident = new Incident();
        incident.setTitle(dto.getTitle());
        incident.setDescription(dto.getDescription());
        incident.setSeverity(dto.getSeverity());
        incident.setLocation(dto.getLocation());

        return incident;
    }
    public static IncidentResponseDTO toDTO(Incident incident){
        return new IncidentResponseDTO(
                incident.getId(),
                incident.getTitle(),
                incident.getDescription(),
                incident.getSeverity(),
                incident.getLocation(),
                incident.getCreatedAt()
        );
    }
}
