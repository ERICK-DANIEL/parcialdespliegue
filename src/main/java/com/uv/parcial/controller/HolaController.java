package com.uv.parcial.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaController {
    
    @GetMapping("/")
    public String inicio() {
        return "Hola, mi nombre es Erick Daniel Martínez Martínez, y espero sacar 10 en el parcial.";
    }
}