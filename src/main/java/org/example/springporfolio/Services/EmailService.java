package org.example.springporfolio.Services;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

        // Inyecta dependencias mediante el constructor.
    public EmailService( final JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void enviarCorreo(String destino, String asunto, String cuerpo){
        SimpleMailMessage message = new SimpleMailMessage();
        // Configura el destinatario del correo.
        message.setTo(destino);
        // Configuración del asunto del correo.
        message.setSubject(asunto);
        // Configuración del contenido del mensaje.
        message.setText(cuerpo);
        // Define quién envía el correo.
        message.setFrom( "email@gmail.com" );

        // Realiza el envio del correo.
        mailSender.send(message);
    }

    // Ahora pasaremos a crear un controlador para el servicio de envío.

} // END Class.
