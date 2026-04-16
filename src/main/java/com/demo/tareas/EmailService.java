package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("emailService")
public class EmailService implements Notificacion {

    @Override
    public void enviarMensaje(String destinatario, String mensaje) {
        System.out.println(" Email a " + destinatario + ": " + mensaje);
    }
}