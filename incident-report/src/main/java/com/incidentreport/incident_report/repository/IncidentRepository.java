package com.incidentreport.incident_report.repository;

import com.incidentreport.incident_report.entity.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.time.LocalDateTime;

public interface IncidentRepository extends JpaRepository<Incident, Long>,
                                            JpaSpecificationExecutor<Incident>{
    List<Incident> findBySeverity(String severity);
    List<Incident> findByCreatedAtBetween(
            LocalDateTime start,
            LocalDateTime end
    );
    List<Incident> findByLocationIgnoreCase(String location);

}