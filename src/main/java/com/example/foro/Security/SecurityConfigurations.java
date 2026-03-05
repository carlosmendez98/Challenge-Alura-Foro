package com.example.foro.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfigurations {


    private final SecurityFilter securityFilter;

    public SecurityConfigurations(SecurityFilter securityFilter) {
        this.securityFilter = securityFilter;
    }


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable())
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(au ->
                        au.requestMatchers(HttpMethod.GET, "/api/foroapi").permitAll()
                                .requestMatchers(HttpMethod.POST,"/api/usuario/login").permitAll()
                        .requestMatchers(HttpMethod.POST,"/api/usuario/registrar").permitAll().anyRequest().authenticated()




                )


                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)

                .build()


                ;


    }

}
