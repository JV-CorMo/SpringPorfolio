package org.example.springporfolio.Controllers;

import org.example.springporfolio.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

//    @GetMapping("/{loginError}")
//    public String login(@PathVariable String loginError) {
//
//    }



}
