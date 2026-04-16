package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("pdfService")
public class PdfService implements Notificacion {

    @Override
    public void enviarMensaje(String destinatario, String mensaje) {
        System.out.println("📄 Generando reporte PDF para " + destinatario + ": " + mensaje);
    }
}