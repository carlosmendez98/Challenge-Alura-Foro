package com.example.foro.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class SecurityFilter extends OncePerRequestFilter {


    private final TokenService tokenService;

    private final AutenticationService autenticationService;

    public SecurityFilter(TokenService tokenService, AutenticationService autenticationService) {
        this.tokenService = tokenService;
        this.autenticationService = autenticationService;
    }


    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var token = recuperarToken(request);
        if (token != null) {
            var subject = this.tokenService.getSubject(token);
            var userDetails = this.autenticationService.loadUserByUsername(subject);
            var authorization = new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(authorization);



        }

        filterChain.doFilter(request, response);
    }

    private String recuperarToken(HttpServletRequest request) {

        var autorizationHeader = request.getHeader("Authorization");
        if (autorizationHeader == null || !autorizationHeader.startsWith("Bearer ") ) {
           return null;

        }
        return autorizationHeader.replace("Bearer ", "");


    }
}
