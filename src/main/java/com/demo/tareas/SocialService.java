package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("socialService")
public class SocialService implements Notificacion {

    @Override
    public void enviarMensaje(String destinatario, String mensaje) {
        System.out.println(" Red social a " + destinatario + ": " + mensaje);
    }
}