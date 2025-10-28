package com.btt_food.rest_food.controllers;

import com.btt_food.rest_food.services.EstadoUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/estadoUsuario")
@RequiredArgsConstructor
class EstadoUsuarioController {

    private final EstadoUsuarioService estadoUsuarioService;

    @GetMapping("/ver")
    public String getEstadoUsuario(Model model) {
        // Agregamos los datos de los platos para la vista
        model.addAttribute("estados", estadoUsuarioService.listarEstados());
        model.addAttribute("view", "estado/estadoUsuario_view"); // plantilla específica para el contenido
        return "layout/layout"; // layout principal
    }

}
