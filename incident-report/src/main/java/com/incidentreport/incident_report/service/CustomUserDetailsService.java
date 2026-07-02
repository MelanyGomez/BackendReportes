package com.incidentreport.incident_report.service;

import com.incidentreport.incident_report.entity.User;
import com.incidentreport.incident_report.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository repository;

    public CustomUserDetailsService(
            UserRepository repository
    ){
        this.repository = repository;
    }
    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        System.out.println("BUSCANDO EMAIL: [" + email + "]");

        User user = repository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException(
                                "Usuario no encontrado"));

        System.out.println("USUARIO ENCONTRADO: " + user.getEmail());

        return org.springframework.security.core.userdetails.User
                .withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name())
                .build();
    }

//    @Override
//    public UserDetails loadByUsername(
//            String email)
//        throws UsernameNotFoundException{
//        User user = repository.findByEmail(email)
//                .orElseThrow(()->new UsernameNotFoundException("Usuario no encontrado"));
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getEmail())
//                .password(user.getPassword())
//                .roles(user.getRole().name())
//                .build();
//    }

}
