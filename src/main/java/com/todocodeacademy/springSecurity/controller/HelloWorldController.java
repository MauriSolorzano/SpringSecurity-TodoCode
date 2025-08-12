package com.todocodeacademy.springSecurity.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@PreAuthorize("denyAll()")
public class HelloWorldController {

    @GetMapping("holaseg")
    @PreAuthorize("isAuthenticated()")
    public String secHelloWorld(){
        return "Hola mundo TodoCode con seguridad";
    }

    @GetMapping("holanoseg")
    @PreAuthorize("permitAll()")
    public String noSecHelloWorld(){
        return "Hola mundo no seguro";
    }
}
