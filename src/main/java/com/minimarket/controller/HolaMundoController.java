package com.minimarket.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Tag(name = "Publico", description = "Endpoints publicos de prueba (no requieren autenticacion)")
public class HolaMundoController {

    @Operation(summary = "Saludo publico", description = "Endpoint publico de verificacion. Devuelve un saludo simple.")
    @GetMapping("/public/hola")
    public String holaMundo() {
        return "\u00A1Hola Mundo!";
    }
}
