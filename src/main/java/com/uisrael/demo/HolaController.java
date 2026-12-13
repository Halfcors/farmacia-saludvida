package com.uisrael.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HolaController {

    @GetMapping("/")
    public Map<String, String> inicio() {
        return Map.of(
            "mensaje", "Hola! Spring Boot 4.0 funcionando correctamente",
            "proyecto", "demo - Farmacia SaludVida",
            "estudiante", "Daryl Morales Lopez",
            "estado", "OK"
        );
    }

    @GetMapping("/saludo")
    public String saludo() {
        return "Bienvenido al sistema de Farmacia SaludVida - Desarrollo de Software I";
    }
}
