package com.incidentreport.incident_report.specification;

import com.incidentreport.incident_report.entity.Incident;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDateTime;

public class IncidentSpecification {
    public static Specification<Incident> hasSeverity(String severity){
        return (root, query, cb) ->
                severity == null
                ? null
                : cb.equal(root.get("severity"), severity);
    }
    public static Specification<Incident> hasLocation(String location){
        return (root, query, cb) ->
                location == null
                ? null
                : cb.equal(root.get("location"), location);
    }
    public static Specification<Incident> createdBetween(LocalDateTime start, LocalDateTime end){
        return(root, query, cb) -> {
            if(start == null || end == null){
                return null;
            }
            return cb.between(
                    root.get("createdAt"),
                    start,
                    end
            );
        };
    }
}
