package com.incidentreport.incident_report.controller;

import com.incidentreport.incident_report.dto.LoginResponseDTO;
import com.incidentreport.incident_report.dto.RefreshTokenRequestDTO;
import com.incidentreport.incident_report.dto.UpdateRoleDTO;
import com.incidentreport.incident_report.dto.UserResponseDTO;
import com.incidentreport.incident_report.service.UserService;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service){
        this.service = service;
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public List<UserResponseDTO> getAllUsers(){
        return service.getAllUsers();
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/role")
    public UserResponseDTO updateRole(
            @PathVariable Long id,
            @RequestBody UpdateRoleDTO dto
    ){
        return service.updateRole(id,dto);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){
        service.deleteUser(id);
    }

    @PostMapping("/refresh")
    public LoginResponseDTO refreshToken(
            @RequestBody
            RefreshTokenRequestDTO dto){
        return service.refreshToken(dto);
    }
}
