package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Users;
import org.example.springporfolio.Repositorys.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UsersRepository usersRepository;

    // PARA ESTE PASO Y PUESTO QUE MI IMPLEMENTACIÓN NO PERMITE
    // ENTRADAS DE LOGIN DE USUARIOS NO REGISTRADOS DERECTAMENTE EN
    // BD, HE CREADO UN ( TEST ) PARA GENERAR UN HASH VÁLIDO Y PODER
    // REALIZAR UN INSERT INTO USER CON EL HASH GENERADO.
    /**
    // Ciframos ( hashear ) las contraseñas de forma "segura".
    // Esta instancia genera hash de forma aleatoria para cada nevo usuario.
    private final PasswordEncoder passwordEncoder;
    public UserService(){
        passwordEncoder = new BCryptPasswordEncoder();
    }
    */

    // Ahora podemos realizar los métodos necesarios
    // para realizar el registro de un Usuario ( Users ), pero,
    // tal como planteo la aplicación solo tendrá acceso al área de administración, quién
    // esté dado de alta implícitamente en la lbase de datos.

    // Registrar un nuevo usuario.
    /**
      public Users registrarUsuario(String username, String password, String email) {
          // Verificar si el usuario ya existe
          if (usersRepository.existsByUsername(username)) {
              throw new RuntimeException("El nombre de usuario ya existe");
          }
          if (usersRepository.existsByEmail(email)) {
              throw new RuntimeException("El email ya está registrado");
          }
          // Crear el usuario Usuario
          Users user = new Users();
          user.setUsername(username);
          // Encripta la contraseña introducida por el nuevo usuario.
          user.setPassword(passwordEncoder.encode(password));
          user.setEmail(email);
          user.setRole( "USER" );
          user.setEnabled(true);

          return usersRepository.save(user);

      }
        */

    public List<Users> getAllUser() {
        return usersRepository.findAll();
    }

    public Optional<Users> findByUsername(String username){
        return usersRepository.findByUsername(username);
    }
    public Boolean existsByUsername(String username){
        return usersRepository.existsByUsername(username);
    }

    /**
    public Boolean existsByEmail(String email){
        return usersRepository.existsByEmail(email);
    }
    */
}
