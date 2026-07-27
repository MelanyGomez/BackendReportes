package com.incidentreport.incident_report.controller;

import com.incidentreport.incident_report.dto.LoginRequestDTO;
import com.incidentreport.incident_report.dto.LoginResponseDTO;
import com.incidentreport.incident_report.dto.RefreshTokenRequestDTO;
import com.incidentreport.incident_report.dto.RegisterRequestDTO;
import com.incidentreport.incident_report.entity.User;
import com.incidentreport.incident_report.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService service;

    public AuthController(UserService service){
        this.service = service;
    }
    @PostMapping("/register")
    public User register(
            @RequestBody RegisterRequestDTO dto){
        return service.register(dto);
    }
    @PostMapping("/login")
    public LoginResponseDTO login(
            @RequestBody LoginRequestDTO dto){
        return service.login(dto);
    }
    @PostMapping("/refresh")
    public LoginResponseDTO refreshToken(
            @RequestBody RefreshTokenRequestDTO dto) {

        return service.refreshToken(dto);
    }


}
