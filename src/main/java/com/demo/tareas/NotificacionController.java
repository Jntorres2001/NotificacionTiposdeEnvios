package com.demo.tareas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NotificacionController {

    private final NotificacionService service;

    public NotificacionController(NotificacionService service) {
        this.service = service;
    }

    @GetMapping("/notificar")
    public String enviar(
            @RequestParam String tipo
    ){
        service.notificar(tipo, "Jennifer", "Hola dinámico 🚀");
        return "Enviado por " + tipo;
    }
}