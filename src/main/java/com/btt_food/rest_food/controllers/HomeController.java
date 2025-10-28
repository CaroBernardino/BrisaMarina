package com.btt_food.rest_food.controllers;

import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HomeController {

    //@GetMapping si muestra solo vista.
    @GetMapping({"/", "/home"})
    public String home(Model model){
        model.addAttribute("view", "home/home_view");
        return "layout/layout";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("view", "login/login_view");
        return "login/login_view"; // busca templates/login/login_view.html
    }

    //pantalla
    @GetMapping("/acceso_denegado")
    public String acceso_denegado(Model model){
        model.addAttribute("view", "acceso_denegado/acceso_denegado_view");
        return "acceso_denegado/acceso_denegado_view";
    }
}
