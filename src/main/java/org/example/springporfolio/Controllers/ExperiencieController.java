package org.example.springporfolio.Controllers;

import org.example.springporfolio.Models.Experience;
import org.example.springporfolio.Models.Lenguage;
import org.example.springporfolio.Models.Proyect;
import org.example.springporfolio.Models.Study;
import org.example.springporfolio.Services.ExperienceService;
import org.example.springporfolio.Services.LenguageService;
import org.example.springporfolio.Services.ProyectService;
import org.example.springporfolio.Services.StudyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard/experiencia")
public class ExperiencieController {

    @Autowired
    private StudyService studyService;
    @Autowired
    private ProyectService proyectService;
    @Autowired
    private ExperienceService experienceService;
    @Autowired
    private LenguageService lenguageService;

    // CREAR / EDITAR
    @PostMapping("/guardar")
    public String guardar( @ModelAttribute("newExperience") Experience experience) {

        experienceService.saveExperience( experience );
        return "redirect:/dashboard";
    }

    // EDITAR (cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editar( @PathVariable Long id, Model model) {
        Experience  experience = experienceService.getExperienceId( id );

        if (experience == null) {
            experience = new Experience();

        }
        model.addAttribute("newExperience", experience);
        model.addAttribute("experiences", experienceService.getAllExperience());


        // Cargar nuevamente todos los modelos. ( Reconstruir todos los modelos )
        model.addAttribute("newProyect", new Proyect());
        model.addAttribute("proyects", proyectService.getAllProyect());
        model.addAttribute( "newStudy", new Study() );
        model.addAttribute("studies", studyService.getAllStudies());
        model.addAttribute( "newLenguage", new Lenguage() );
        model.addAttribute( "lenguages", lenguageService.getAllLanguage());


        // retorna la vista completa.
        return "admin/dashboard";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        // La eliminación dejará el hueco del nº-Id vacío.
        // Esto se asume para no romper posibles relaciones.
        studyService.deleteStudy(id);
        return "redirect:/dashboard";
    }
}
