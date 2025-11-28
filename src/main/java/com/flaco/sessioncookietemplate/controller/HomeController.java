package com.flaco.sessioncookietemplate.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    // Endpoint Pubblico (grazie alla modifica nel SecurityConfig)
    @GetMapping("/")
    public String home() {
        return "<h1>Session Demo!</h1> <p>This is a public page. <a href='/home'>Login now!</a></p>";
    }

    // Endpoint Privato (richiede Login)
    @GetMapping("/home")
    public String privateHome(Authentication authentication) {
        // 'authentication' viene iniettato automaticamente da Spring se c'è una sessione valida
        return "<h1>What's good, " + authentication.getName() + "!</h1> " +
               "<p>VALID SESSION COOKIE.</p>" +
               "<br><a href='/logout'>Logout!</a>";
    }
}