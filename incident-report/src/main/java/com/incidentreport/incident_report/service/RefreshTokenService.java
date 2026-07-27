package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.entity.RefreshToken;
import com.incidentreport.incident_report.entity.User;
import com.incidentreport.incident_report.exception.ResourceNotFoundException;
import com.incidentreport.incident_report.repository.RefreshTokenRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshTokenService(RefreshTokenRepository repository){
        this.repository = repository;
    }
    //crea un nuevo refreshToken
    public RefreshToken createRefreshToken(User user){
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpirationDate(LocalDateTime.now().plusDays(7));
        return repository.save(refreshToken);
    }
    //Buscar por token
    public RefreshToken findByToken(String token){
        return repository.findByToken(token)
                .orElseThrow(()->
                        new RuntimeException("Refresh Token no encontrado"));
    }
    //verificar expiracion
    public boolean isExpired(RefreshToken token){
        return token.getExpirationDate().isBefore(LocalDateTime.now());
    }
    //eliminar un token
    public void deleteToken(RefreshToken token){
        repository.delete(token);
    }
    //eliminar todos los tokens
    public void deleteUserTokens(User user){
        repository.deleteByUser(user);
    }


}
