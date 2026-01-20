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
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Path;
import java.nio.file.Paths;

@Controller
@RequestMapping("/dashboard/lenguage")
public class LenguageController {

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
    public String guardar( @ModelAttribute("newLenguage") Lenguage lenguage, @RequestParam("imagen") MultipartFile imagen) {

        if (!imagen.isEmpty()) {
            try {
                // Carpeta dentro del proyecto donde se guardarán las imágenes
                String uploadDir = "src/main/resources/static/imgs/img_tecnology/";

                // Asegurarse que la carpeta existe
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();

                // Nombre único del archivo
                String nombreArchivo = System.currentTimeMillis() + "_" + imagen.getOriginalFilename();

                // Guardar el archivo físicamente
                Path rutaArchivo = Paths.get(uploadDir + nombreArchivo);
                imagen.transferTo(rutaArchivo);

                // Guardar la ruta relativa en la BD (para usar en Thymeleaf)
                lenguage.setIcono_url("/imgs/img_tecnology/" + nombreArchivo);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        lenguageService.saveLenguage(lenguage);
        return "redirect:/dashboard";
    }

    // EDITAR (cargar datos en el formulario)
    @GetMapping("/editar/{id}")
    public String editar( @PathVariable Long id, Model model) {
        Lenguage  lenguages = lenguageService.getLanguageById( id );

        if (lenguages == null) {
            lenguages = new Lenguage();

        }
        model.addAttribute("newLenguage", lenguages);
        model.addAttribute("lenguages", lenguageService.getAllLanguage());


        // Cargar nuevamente todos los modelos. ( Reconstruir todos los modelos )
        model.addAttribute("newProyect", new Proyect());
        model.addAttribute("proyects", proyectService.getAllProyect());
        model.addAttribute( "newStudy", new Study() );
        model.addAttribute("studies", studyService.getAllStudies());
        model.addAttribute("newExperience", new Experience());
        model.addAttribute("experiences", experienceService.getAllExperience());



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
