package com.ingedwin.springboot.aop.springboot_aop.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ingedwin.springboot.aop.springboot_aop.interfaces.GreetingService;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class GreetingController {

    /*
     * El ResponseEntity es una respuesta de tipo HTTP el cual nosotros podremos controlar
     * codigos de estados, headers o los bodys de una respuesta tipo HTTP
     * 
     * el metodo ok es una respuesta que dara el ResponseEntity en caso de ser un OK (200) en la
     * respuesta del request
     */

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/greeting")
    public ResponseEntity<?> greeting() {
        return ResponseEntity.ok(Collections.singletonMap("greeting", greetingService.sayHello("Pepe", "Hola")));
    }
    
}
