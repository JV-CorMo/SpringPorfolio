package org.example.springporfolio.Controllers;

import org.example.springporfolio.Models.*;
import org.example.springporfolio.Services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/admin/proyectos")
public class ProyectController {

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
    public String guardar( @ModelAttribute Proyect proyect, @RequestParam("imagen") MultipartFile imagen) {
        if (!imagen.isEmpty()) {
            try {
                // Carpeta dentro del proyecto donde se guardarán las imágenes
                String uploadDir = "src/main/resources/static/imgs/img_proyectos/";

                // Asegurarse que la carpeta existe
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // Nombre único del archivo
                String nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();

                // Guardar el archivo físicamente
                Path rutaArchivo = Paths.get(uploadDir + nombreArchivo);
                imagen.transferTo(rutaArchivo);

                // Guardar la ruta relativa en la BD (para usar en Thymeleaf)
                proyect.setImagen_url("/imgs/img_proyectos/" + nombreArchivo);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        proyectService.saveProyect(proyect);
        return "redirect:/dashboard";
    }

    // EDITAR (cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        model.addAttribute("experiences", experienceService.getAllExperience());
        model.addAttribute("proyects", proyectService.getAllProyect());
        model.addAttribute("studies", studyService.getAllStudies());
        model.addAttribute("lenguages", lenguageService.getAllLanguage());
        model.addAttribute("info", infoService.getAllInfo());

        model.addAttribute("proyect", proyectService.getProyectId(id));
        model.addAttribute("proyects", proyectService.getAllProyect());

        return "admin/dashboard";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        // La eliminación dejará el hueco del nº-Id vacío.
        // Esto se asume para no romper posibles relaciones.
        proyectService.deleteProyect(id);
        return "redirect:/dashboard";
    }
}
