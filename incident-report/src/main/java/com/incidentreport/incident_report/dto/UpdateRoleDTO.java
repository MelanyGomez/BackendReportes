package com.incidentreport.incident_report.dto;

import com.incidentreport.incident_report.entity.Role;

public class UpdateRoleDTO {
    private Role role;

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
