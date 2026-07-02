package com.incidentreport.incident_report.exception;

public class IncidentNotFoundException extends RuntimeException {
    public IncidentNotFoundException(String message){
        super(message);
    }
}
