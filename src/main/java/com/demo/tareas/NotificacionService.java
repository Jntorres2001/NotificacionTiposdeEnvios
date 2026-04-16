package com.demo.tareas;

import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class NotificacionService {

    private final Map<String, Notificacion> servicios;

    // Spring inyecta TODOS los services automáticamente
    public NotificacionService(Map<String, Notificacion> servicios) {
        this.servicios = servicios;
    }

    public void notificar(String tipo, String usuario, String mensaje){

        Notificacion sender = Optional.ofNullable(servicios.get(tipo))
                .orElseThrow(() -> new TipoEnvioNoSoportadoException(tipo));

        sender.enviarMensaje(usuario, mensaje);
    }
}