package org.example.springporfolio.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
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
        // Inicio página principal Admin.
        // Nuevos objetos para capturar datos del formulario.
         model.addAttribute( "newProyect", new Proyect() );
         model.addAttribute( "newStudy", new Study() );
         model.addAttribute( "newExperience", new Experience() );
         model.addAttribute( "newLenguage", new Lenguage() );
         model.addAttribute( "newInfo", new Info() );
      //   model.addAttribute( "newInfo", new Info() );


        // Obtengo todos los datos de BD.
        List<Proyect> proyects = proyectService.getAllProyect();
        List<Study> studies = studyService.getAllStudies();
        List<Experience> experiences = experienceService.getAllExperience();
        List<Lenguage> lenguages = lenguageService.getAllLanguage();
        List<Info>  infos = infoService.getAllInfo();

        // Construye los modelos con los datoso.
        model.addAttribute("proyects", proyects);
        model.addAttribute("studies", studies);
        model.addAttribute("experiences", experiences);
        model.addAttribute("lenguages", lenguages);
        model.addAttribute("infos", infos);


        return "admin/dashboard";

    }
}
