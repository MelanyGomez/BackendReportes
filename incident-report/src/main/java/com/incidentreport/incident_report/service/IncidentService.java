package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.dto.IncidentRequestDTO;
import com.incidentreport.incident_report.dto.IncidentResponseDTO;
import com.incidentreport.incident_report.entity.Incident;
import com.incidentreport.incident_report.exception.IncidentNotFoundException;
import com.incidentreport.incident_report.repository.IncidentRepository;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import com.incidentreport.incident_report.specification.IncidentSpecification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class IncidentService{
    //El final quiere decir que esa dependencia no la pueden cambiar despues, se crea y declara desde el constructor
    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository){
        this.repository = repository;
    }
//FORMA INCIAL TOMANDO LA ENTIDAD
//    public List<Incident> getAllIncidents(){
//        return repository.findAll();
//    }

    /* USANDO DTO SIN PAGINACION
    public List<IncidentResponseDTO> getAllIncidents(){
        return repository.findAll()
                .stream()
                .map(IncidentMapper::toDTO)
                .toList();
    }
     */
//      USANDO PAGINACION PARA REDUCIR LA CARGA EN MEMORIA
    public Page<IncidentResponseDTO> getAllIncidents(Pageable pageable){
        return repository.findAll(pageable)
                .map(IncidentMapper::toDTO);
    }

//    public Incident createIncident(Incident incident){
//        return repository.save(incident);
//    }
    public IncidentResponseDTO createIncident(IncidentRequestDTO dto){
        Incident incident = IncidentMapper.toEntity(dto);
        Incident savedIncident = repository.save(incident);
        return IncidentMapper.toDTO(savedIncident);
    }

    public IncidentResponseDTO getIncidentById(Long id){
        Incident incident = repository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException("Incidente no encontrado"));
        return IncidentMapper.toDTO(incident);
    }

    public void deleteIncident(Long id){
        repository.deleteById(id);
    }

    public IncidentResponseDTO updateIncident(Long id, IncidentRequestDTO dto) {

        Incident incident = repository.findById(id)
                .orElseThrow(() -> new IncidentNotFoundException("Incidente no encontrado"));

        incident.setTitle(dto.getTitle());
        incident.setDescription(dto.getDescription());
        incident.setSeverity(dto.getSeverity());
        incident.setLocation(dto.getLocation());

        Incident updated = repository.save(incident);
        return IncidentMapper.toDTO(updated);
    }

    public List<IncidentResponseDTO> getBySeverity(String severity){
        return repository.findBySeverity(severity)
                .stream()
                .map(IncidentMapper::toDTO)
                .toList();
    }

    public List<IncidentResponseDTO> getByDateRange(
            LocalDateTime start,
            LocalDateTime end){
        return repository.findByCreatedAtBetween(start,end)
                .stream()
                .map(IncidentMapper::toDTO)
                .toList();
    }
    public List<IncidentResponseDTO> getByLocation(String location){
        return repository.findByLocationIgnoreCase(location)
                .stream()
                .map(IncidentMapper::toDTO)
                .toList();
    }
//    FILTROS COMBINADOS
    public List<IncidentResponseDTO> searchIncidents(
            String severity,
            String location,
            LocalDateTime start,
            LocalDateTime end){
        Specification<Incident> specification =
                Specification.where(
                        IncidentSpecification.hasSeverity(severity))
                        .and(IncidentSpecification.hasLocation(location))
                        .and(IncidentSpecification.createdBetween(start,end));
        return repository.findAll(specification)
                .stream()
                .map(IncidentMapper::toDTO)
                .toList();
    }
}
