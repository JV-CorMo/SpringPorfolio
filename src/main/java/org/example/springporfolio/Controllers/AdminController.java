package org.example.springporfolio.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@Controller
public class AdminController {

    // Tiene que llamar a servicios.
    @Autowired
    private ExperienceService experienceService;
    @Autowired
    private InfoService infoService;
    @Autowired
    private LenguageService lenguageService;
    @Autowired
    private ProyectService proyectService;
    @Autowired
    private StudyService studyService;


    @RequestMapping("/dashboard")
    public String dashboard( Model  model) {

        // Obtengo todos los datos
        List<Experience> experiences = experienceService.getAllExperience();
        List<Proyect>       proyects = proyectService.getAllProyect();
        List<Study>          studies = studyService.getAllStudies();
        List<Lenguage>     lenguages = lenguageService.getAllLanguage();



        model.addAttribute("experiences", experiences);
        model.addAttribute("proyects", proyects);
        model.addAttribute("studies", studies);
        model.addAttribute("lenguages", lenguages);
        model.addAttribute("info", infoService.getAllInfo());


        if (!model.containsAttribute("study")) {
            model.addAttribute("study", new Study());
        }
        if (!model.containsAttribute("proyect")) {
            model.addAttribute("proyect", new Proyect());
        }

      /*  model.addAttribute("proyect", new Proyect());
        model.addAttribute("study", new Study());  */


        return "admin/dashboard";

    }
}
