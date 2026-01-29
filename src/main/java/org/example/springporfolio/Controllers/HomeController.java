package org.example.springporfolio.Controllers;

import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
public class HomeController {
    // Tiene que llamar al servicio.

        @Autowired
        private ExperienceService experienceService;
        @Autowired
        private InfoService infoService;
        @Autowired
        private StudyService studyService;
        @Autowired
        private ProyectService proyectService;
        @Autowired
        private LenguageService lenguageService;

//        @Autowired
//        private UserService userService;

    @RequestMapping("/")
    public String index(  Model  model) {

        // List<Users> user = userService.getAllUser();

        // Obtengo todos los datos
        List<Experience> experiencias = experienceService.getAllExperience();
        List<Study>           studies = studyService.getAllStudies();
        List<Proyect>        proyects = proyectService.getAllProyect();
        List<Lenguage>      lenguages = lenguageService.getAllLanguage();

        model.addAttribute("experiencias", experiencias);
        model.addAttribute("estudios", studies);
        model.addAttribute("proyectos", proyects);
        model.addAttribute("lenguages", lenguages);
        model.addAttribute("info", infoService.getAllInfo());



        return "index";
    }
}
