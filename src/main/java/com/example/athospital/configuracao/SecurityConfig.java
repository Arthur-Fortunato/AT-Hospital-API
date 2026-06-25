package com.example.athospital.configuracao;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth ->
                auth.requestMatchers("/actuator/health").authenticated()
                        .requestMatchers("/pacientes/**").hasRole("ADMIN")
                        .requestMatchers("/medicos/**").hasAnyRole("ADMIN", "MEDICO")
                        .requestMatchers("/consultas/**").hasAnyRole("ADMIN", "MEDICO").anyRequest().authenticated())
                .httpBasic(Customizer.withDefaults());
        return http.build();
    }

    @Bean
    InMemoryUserDetailsManager user() {
        UserDetails admin = User.builder().username("admin").password("{noop}123456789").roles("ADMIN").build();
        return new InMemoryUserDetailsManager(admin);
    }
}