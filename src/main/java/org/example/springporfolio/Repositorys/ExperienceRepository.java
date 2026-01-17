package org.example.springporfolio.Repositorys;

import org.example.springporfolio.Models.Experience;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

        // Por el momento no es necesario implementar nada.
        // JpaRepositoyr ya proporciona los ( finds | save | delete )

        // Nota -> En este caso el repositorio ES SOLO UN PUENTE A LA BD, NO lleva lógica


}
