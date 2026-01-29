package org.example.springporfolio;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class GenerateHashTest {

    // Este Test es para crear un HASH.
    // El motivo es como tengo estructurado el hacceso al área privada.
    // Por tanto, es para realizar un INSERT INTO directo en la BD
    // con un Hash válido en la columna password.

    @Test
    void generarTextHash(){
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        String texto = passwordEncoder.encode("practica");
        System.out.println("Este es el HASH: " + texto);

        // $2a$10$48rD0.xzgKZUMDqcUdum.uK3kMCejIQjXFswkFZvb2nfqCfWphwXW
    }
}
