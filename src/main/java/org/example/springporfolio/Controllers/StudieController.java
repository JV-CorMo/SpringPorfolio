package org.example.springporfolio.Controllers;

import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/estudios")
public class StudieController {

    @Autowired
    private ProyectService proyectService;
    @Autowired
    private ExperienceService experienceService;
    @Autowired
    private StudyService studyService;
    @Autowired
    private LenguageService lenguageService;

    @Autowired
    private InfoService infoService;


    // CREAR / EDITAR
    @PostMapping("/guardar")
    public String guardar( @ModelAttribute Study study) {

        studyService.saveStudy( study );
        return "redirect:/dashboard";
    }

    // EDITAR (cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        // Esta parte del method debo refactorizar a un method común privado.
        // Tipo nose, loadDashboard(model) o algo así. Evitará la duplicación??
        // Esto para todos los controllers.
        model.addAttribute( "experiences" , experienceService.getAllExperience());
        model.addAttribute("proyects", proyectService.getAllProyect());
        model.addAttribute("studies", studyService.getAllStudies());
        model.addAttribute("lenguages", lenguageService.getAllLanguage());
        model.addAttribute("info", infoService.getAllInfo());

        model.addAttribute("study", studyService.getStudyId(id));
        model.addAttribute("studies", studyService.getAllStudies());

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
