package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.dto.*;
import com.incidentreport.incident_report.entity.Role;
import com.incidentreport.incident_report.entity.User;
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

    public UserService(UserRepository repository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {

        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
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
        String token =
                jwtService.generateToken(
                        user.getEmail(),
                        user.getRole().name());
        return new LoginResponseDTO(token);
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