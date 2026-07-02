package com.incidentreport.incident_report.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.jspecify.annotations.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.incidentreport.incident_report.service.JwtService;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.List;



import java.io.IOException;
import java.rmi.ServerException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter{

    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserDetailsService userDetailsService
    ){
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain)
            throws IOException, ServletException {
        String authHeader = request.getHeader("Authorization");
        if(authHeader == null || !authHeader.startsWith("Bearer ")){
            filterChain.doFilter(request, response);
            return;
        }
        String token = authHeader.substring(7);
        String email;
        String role;
        try{
            email = jwtService.extractUsername(token);
            role = jwtService.extractRole(token);
//            System.out.println("EMAIL DEL TOKEN: [" + email + "]");
           System.out.println("ROLE DEL TOKEN: [" + role + "]");
//            System.out.println("Token: "+token);
//            System.out.println("EMAIL DEL TOKEN: " + email);
//            System.out.println("ROLE DEL TOKEN: " + role);
        }catch (Exception e){
            filterChain.doFilter(request, response);
            return;
        }

        if(email != null &&
                SecurityContextHolder.getContext().getAuthentication() == null){
            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(email);
            if (jwtService.isTokenValid(token, userDetails.getUsername())){
//                SimpleGrantedAuthority es para envolver o proteger el ro, para que s mo se vaya solo la palabra ADMIN
                List<SimpleGrantedAuthority> authorities =
                        List.of(
                                new SimpleGrantedAuthority(
                                        "ROLE_" + role
                                )
                        );
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        authorities
                );
//                System.out.println("AUTHORITIES: " + authorities);
                SecurityContextHolder.getContext()
                        .setAuthentication(authToken);
            }
//            if(jwtService.isTokenValid(
//                    token,
//                    userDetails.getUsername())){
//                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
//                        userDetails,
//                        null,
//                        userDetails.getAuthorities()
//                );
//                SecurityContextHolder.getContext()
//                        .setAuthentication(authToken);
//            }
        }
        filterChain.doFilter(request, response);
    }


}
