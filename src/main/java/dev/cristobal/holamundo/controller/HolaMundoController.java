package dev.cristobal.holamundo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/saludo")
@RestController
public class HolaMundoController {

    @GetMapping
    public String saludar() {
        return "Hola Mundo";
    }
}
