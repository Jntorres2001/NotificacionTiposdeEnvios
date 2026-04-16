package com.demo.tareas;

import org.springframework.stereotype.Service;

@Service("excelService")
public class ExcelService implements Notificacion {

    @Override
    public void enviarMensaje(String destinatario, String mensaje) {
        System.out.println("📊 Generando reporte Excel para " + destinatario + ": " + mensaje);
    }
}