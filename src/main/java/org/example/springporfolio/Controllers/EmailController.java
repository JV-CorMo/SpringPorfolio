package org.example.springporfolio.Controllers;

import org.example.springporfolio.Services.EmailService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Indicamos así, que esta clase maneja solicitudes de HTTP.
@RestController("/email")
public class EmailController {
    private final EmailService emailService;

    public EmailController(final EmailService emailService) {
        this.emailService = emailService;
    }
    // Definimos ra ruta POST para el envío de correos.
    @PostMapping("/enviar")
    public String enviarCorreo(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String body){
        // Llamamos al servicio de envío del correo.
        emailService.enviarCorreo(to, subject, body);
        // Devolvemos un mensaje de confirmación.
        return "OK, Se envío el correo correctamente a" + to;
    }

    // Ahora podemos pasar a crear la vista
    // con el formulario para realizar el contacto mediante correo.
}
