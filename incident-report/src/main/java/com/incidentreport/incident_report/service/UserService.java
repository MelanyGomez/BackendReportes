package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.dto.*;
import com.incidentreport.incident_report.entity.RefreshToken;
import com.incidentreport.incident_report.entity.Role;
import com.incidentreport.incident_report.entity.User;
import com.incidentreport.incident_report.service.RefreshTokenService;
import com.incidentreport.incident_report.exception.ResourceNotFoundException;
import com.incidentreport.incident_report.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.incidentreport.incident_report.service.JwtService;


import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final RefreshTokenService refreshTokenService;

    public UserService(UserRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService, RefreshTokenService refreshTokenService) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.refreshTokenService = refreshTokenService;
    }


    public User register(RegisterRequestDTO dto){

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        user.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );

        user.setRole(Role.OPERATOR);

        return repository.save(user);
    }

    public LoginResponseDTO login(LoginRequestDTO dto){
        User user = repository.findByEmail(dto.getEmail())
                .orElseThrow(()->
                        new RuntimeException("Usuario no encontrado"));

        boolean validPassword =
                passwordEncoder.matches(
                        dto.getPassword(),
                        user.getPassword());
        if(!validPassword){
            throw new RuntimeException("Contraseña incorrecta");
        }
        String accessToken =
                jwtService.generateAccessToken(
                        user.getEmail(),
                        user.getRole().name());
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user);
        return new LoginResponseDTO(accessToken, refreshToken.getToken());
    }
    public LoginResponseDTO refreshToken(RefreshTokenRequestDTO dto){
        RefreshToken refreshToken = refreshTokenService.findByToken(dto.getRefreshToken());
        if(refreshTokenService.isExpired(refreshToken)){
            throw new RuntimeException("Refresh Token Expirado");
        }
        User user = refreshToken.getUser();
        String newUserToken = jwtService.generateAccessToken(user.getEmail(),user.getRole().name());

        return new LoginResponseDTO(
                newAccessToken,
                refreshToken.getToken()
        );

//        String refreshToken = dto.getRefreshToken();
//
//        String email = jwtService.extractUsername(refreshToken);
//
//        User user = repository.findByEmail(email)
//                .orElseThrow(() ->
//                        new ResourceNotFoundException("Usuario no encontrado"));
//
//        if(!jwtService.isTokenValid(refreshToken, user.getEmail())){
//            throw new RuntimeException("Refresh Token inválido");
//        }
//
//        String newAccessToken =
//                jwtService.generateAccessToken(
//                        user.getEmail(),
//                        user.getRole().name());
//
//        return new LoginResponseDTO(
//                newAccessToken,
//                refreshToken
//        );
    }
    //Genera una lista de todos los usuarios
    public List<UserResponseDTO> getAllUsers(){
        return repository.findAll()
                .stream()
                .map(user -> new UserResponseDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                )).toList();
    }
    public UserResponseDTO updateRole(
            Long id,
            UpdateRoleDTO dto
    ){
        User user = repository.findById(id)
                .orElseThrow(()->
                        new RuntimeException("Usuario no encontrado"));
        user.setRole(dto.getRole());
        User savedUser = repository.save(user);
        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getRole()
        );
    }
    public void deleteUser(Long id){
        User user = repository.findById(id)
                .orElseThrow(()->new RuntimeException("Usuario no encontrado"));
        repository.delete(user);

    }
}