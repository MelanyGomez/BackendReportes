package com.incidentreport.incident_report.repository;

import com.incidentreport.incident_report.entity.RefreshToken;
import com.incidentreport.incident_report.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long>{

    //Da todos los tokens
    Optional<RefreshToken> findByToken(String token);
    //da el token de ese usuario
    List<RefreshToken> findByUser(User user);
    //da los tokens activos
    List<RefreshToken> findByUserAndRevokedFalse(User user);

    void deleteByUser(User user);
}
