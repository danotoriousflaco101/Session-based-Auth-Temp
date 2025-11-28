package com.flaco.sessioncookietemplate.config;

import com.flaco.sessioncookietemplate.security.CustomUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomUserDetailsService customUserDetailsService;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService) {
        this.customUserDetailsService = customUserDetailsService;
    }

    // BCrypt 
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Auth provider (chi è e come si autentica)
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(customUserDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // Security Filter Chain 
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // CSRF off x demo MAI IN PROD!!!
            .csrf(csrf -> csrf.disable())
            
            // Gestione Autorizzazioni
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/auth/**", "/h2-console/**").permitAll() // Login e DB console aperti a tutti
                .anyRequest().authenticated() // Tutto il resto richiede login
            )
            
            // Configurazione H2 necessaria perché usa i frame
            .headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()))
            
            // Standard Session Login
            .formLogin(form -> form
                // LoginPage di default di Spring
                // Spring gestirà automaticamente la POST su /login
                .defaultSuccessUrl("/home", true) // Se il login va a buon fine, vai qui
                .permitAll()
            )
            
            // LOGOUT CONFIGURATION
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout") // dopo il logout vai qui
                .deleteCookies("JSESSIONID") // Pulizia fondamentale!!!!!
                .permitAll()
            )
            
            // SESSION MANAGEMENT
            // IF_REQUIRED è il default: crea la sessione solo se l'utente si logga.
            .sessionManagement(session -> session
                .sessionCreationPolicy(SessionCreationPolicy.IF_REQUIRED)
            );

        return http.build();
    }
}