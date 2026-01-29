package org.example.springporfolio.Repositorys;

import org.example.springporfolio.Models.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    // Buscar usuario por nombre de usuario
    Optional<Users> findByUsername( String username);

    // Verificar si existe un usuario con ese username
    Boolean existsByUsername(String username);

    /*
    // Verificar si existe un usuario con ese email
    Boolean existsByEmail(String email);
     */

}
