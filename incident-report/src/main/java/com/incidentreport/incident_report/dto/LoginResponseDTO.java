package com.incidentreport.incident_report.dto;

public class LoginResponseDTO {
    private String token;

    public LoginResponseDTO(String token){
        this.token = token;
    }
    public String getToken(){
        return token;
    }
}
