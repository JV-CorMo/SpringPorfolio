package org.example.springporfolio.Services;

import org.example.springporfolio.Models.Experience;
import org.example.springporfolio.Repositorys.ExperienceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/** < NOTA >
 * - Los servicios deben hacer:
 *      - Usar el repositorio.
 *      - Exponer los métodos que representan acciones de negocio.
 *      - SERÁ Llamado en controllers por el correspondiente ( MVC o REST ).
 * ---------------------------------------------------------------
 * - El servicio depende del repositorio.
 * - El servicio controla el flujo lógico de acceso a la BD,
 *
*/
@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository experienceRepository;

    public List<Experience> getAllExperience() {
        return experienceRepository.findAll();
    }
    public Experience getExperienceId(Long id) {
        // orElse(null) evita excepciones si no existe
        return experienceRepository.findById( id ).orElse(null);
    }
    public Experience saveExperience(Experience experience) {
        return experienceRepository.save(experience);
    }
    public void deleteExperience(Long id) {
        experienceRepository.deleteById(id);
    }


}
