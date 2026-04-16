package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("smsService")
public class SmsService implements Notificacion {

    @Override
    public void enviarMensaje(String destinatario, String mensaje) {
        System.out.println(" SMS a " + destinatario + ": " + mensaje);
    }
}
