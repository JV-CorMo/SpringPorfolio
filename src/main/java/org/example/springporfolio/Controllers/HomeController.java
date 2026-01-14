package org.example.springporfolio.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class HomeController {

    // Tiene que llamar al servicio InfoServicio.

    @RequestMapping("/")
    public String index() {
        return "index";
    }
}
