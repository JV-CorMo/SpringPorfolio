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

        model.addAttribute( "newProyect", new Proyect() );
        // Obtengo todos los datos
        List<Proyect> proyects = proyectService.getAllProyect();

        model.addAttribute("proyects", proyects);

        return "admin/dashboard";

    }
}
