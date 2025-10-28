package com.btt_food.rest_food.controllers;

import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.services.RolService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/rol")
@RequiredArgsConstructor
public class RolController {

    private final RolService rolService;

    @GetMapping("/ver")
    public String verRoles(Model model) {
        model.addAttribute("roles", rolService.listarRoles());
        model.addAttribute("nuevoRol", new Rol()); // Objeto para el modal de agregar
        model.addAttribute("view", "rol/roles_view"); // Nombre de la vista Thymeleaf
        return "layout/layout"; // Asumiendo que usas un layout principal
    }

    @PostMapping("/crear")
    public String crearRol(@ModelAttribute("nuevoRol") Rol rol, RedirectAttributes redirect) {
        switch (rolService.crearRol(rol)) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Rol creado exitosamente");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El nombre de rol ya existe");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al crear el rol");
                break;
        }
        return "redirect:/rol/ver";
    }
}
