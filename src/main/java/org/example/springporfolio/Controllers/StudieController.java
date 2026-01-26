package org.example.springporfolio.Controllers;

import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dashboard/estudios")
public class StudieController {

    @Autowired
    private StudyService studyService;
    @Autowired
    private ProyectService proyectService;
    @Autowired
    private ExperienceService experienceService;
    @Autowired
    private LenguageService lenguageService;
    @Autowired
    private InfoService infoService;

    // CREAR / EDITAR
    @PostMapping("/guardar")
    public String guardar( @ModelAttribute("newStudy") Study study) {

        studyService.saveStudy( study );
        return "redirect:/dashboard";
    }

    // EDITAR (cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Study study = studyService.getStudyId( id );
        if (study == null) {
            study = new Study();

        }
        model.addAttribute("newStudy", study);
        model.addAttribute("studies", studyService.getAllStudies());


        // Cargar nuevamente todos los modelos. ( Reconstruir todos los modelos )
        model.addAttribute("newProyect", new Proyect());
        model.addAttribute("proyects", proyectService.getAllProyect());
        model.addAttribute( "newExperience", new Experience() );
        model.addAttribute( "experiences", experienceService.getAllExperience() );
        model.addAttribute( "newLenguage", new Lenguage() );
        model.addAttribute( "lenguages", lenguageService.getAllLanguage());
        model.addAttribute("newInfo", new Info() );
        model.addAttribute("infos", infoService.getAllInfo());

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
