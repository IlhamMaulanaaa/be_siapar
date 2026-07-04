package com.siagaapar.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/uploads/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/buildings/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/apars/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/damage-reports").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/education/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/evacuation-simulations/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/buildings").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/buildings/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/buildings/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/floors/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/floors/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/floors/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/apar-points/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/api/apar-points/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/apar-points/**").hasRole("ADMIN")
                .requestMatchers("/api/apars/**").hasAnyRole("ADMIN", "INSPECTOR")
                .requestMatchers("/api/inspections/**").hasAnyRole("ADMIN", "INSPECTOR")
                .requestMatchers(HttpMethod.GET, "/api/damage-reports").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PATCH, "/api/damage-reports/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/api/damage-reports/**").hasRole("ADMIN")
                .requestMatchers("/api/dashboard/**").hasAnyRole("ADMIN", "INSPECTOR")
                .requestMatchers(HttpMethod.GET, "/api/floors/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/apar-points/**").permitAll()
                .anyRequest().authenticated()
            )
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
