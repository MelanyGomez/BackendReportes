package com.incidentreport.incident_report.controller;

import com.incidentreport.incident_report.dto.IncidentRequestDTO;
import com.incidentreport.incident_report.dto.IncidentResponseDTO;
import com.incidentreport.incident_report.entity.Incident;
import com.incidentreport.incident_report.service.IncidentService;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin ("*")

public class IncidentController {
    private final IncidentService service;

    public IncidentController(IncidentService service){
        this.service = service;
    }

    //sirve para mapear solicitudes HTTP de tipo GET a métodos específicos en un controlador.
    // Es una abreviatura de @RequestMapping(method = RequestMethod.GET)
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISOR')")
    @GetMapping
    public Page<IncidentResponseDTO>
    getAllIncidents(Pageable pageable){

        return service.getAllIncidents(pageable);
    }
    @PreAuthorize("hasAnyRole('ADMIN', 'SUPERVISOR')")
    @GetMapping("/{id}")
    public IncidentResponseDTO getIncidentById(
            @PathVariable Long id){
        return service.getIncidentById(id);
    }
    //
    @PreAuthorize("hasRole('OPERATOR')")
    @PostMapping
    public IncidentResponseDTO createIncident(
            @Valid @RequestBody IncidentRequestDTO dto){
        return service.createIncident(dto);
    }

    @PreAuthorize("hasRole('OPERATOR')")
    @PutMapping("/{id}")
    public IncidentResponseDTO updateIncident(
            @PathVariable Long id,
            @Valid @RequestBody IncidentRequestDTO dto) {

        return service.updateIncident(id, dto);
    }
//    @DeleteMapping("/{id}")
//    public void deleteIncident(@PathVariable Long id){
//        service.deleteIncident(id);
//    }

    @GetMapping("/severity/{severity}")
    public List<IncidentResponseDTO> getBySeverity(@PathVariable String severity){
        return service.getBySeverity(severity);
    }

    @GetMapping("/date-range")
    public List<IncidentResponseDTO> getByDateRange(
            @RequestParam LocalDateTime start,
            @RequestParam LocalDateTime end){
        return service.getByDateRange(start, end);
    }

    @GetMapping("/location/{location}")
    public List<IncidentResponseDTO> getByLocation(@PathVariable String location){
        return service.getByLocation(location);
    }

    @GetMapping("/search")
    public List<IncidentResponseDTO> searchIncidents(
            @RequestParam(required = false)
            String severity,
            @RequestParam(required = false)
            String location,
            @RequestParam(required = false)
            LocalDateTime start,
            @RequestParam(required = false)
            LocalDateTime end){
        return service.searchIncidents(
                severity,
                location,
                start,
                end
        );
    }
    //Restringir endpoints
    //Solo el admin puede eliminar incidentes
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteIncident(@PathVariable Long id){
        service.deleteIncident(id);
    }
    //Solo el admin y el supervisor pueden consultar incidentes
}