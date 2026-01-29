package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Proyect;
import org.example.springporfolio.Models.Users;
import org.example.springporfolio.Repositorys.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.Collections;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// Esta clase es importante para que Spring Segurity pueda hacer login contra la BD.

@Service
public class CustonUserDetailsService implements UserDetailsService {
    // Esta clase obtinen el usuario y sus permisos, dado un username.
    // Hace de puente entre la BD y SpringSecurity.

    // Inyectamos el repositorio de usuarios para buscarlos en la BD
    // mediante ( findByUsername() )
    @Autowired
    private UsersRepository usersRepository;

    // Este méto es llamado SIEMPRE automaticamente por Sprint Security.
    // Esto para cuando se intenta hacer login.
    @Override
    public UserDetails loadUserByUsername( String username)
            throws UsernameNotFoundException {
        // Busca el usuario en la base de datos.
        Users user = usersRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "ERROR DE ACCESO"));

        // Convertir a UserDetails -> String Segurity
        // Porque Spring Segurity No trabaja con la entidad Users.
        return new User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                Collections.singletonList(new SimpleGrantedAuthority( "ROLE_" + user.getRole()))

        );
    }
}
