package org.example.springporfolio.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class AdminController {

    // Tiene que llamar al servicio Dashboard.

    @RequestMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard.html";
    }
}
