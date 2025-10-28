package com.btt_food.rest_food.controllers;

import com.btt_food.rest_food.models.Contactenos;
import com.btt_food.rest_food.services.ContactoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
@RequestMapping("/contacto")
public class ContactoController {

    private final ContactoService contactoService;

    @GetMapping("/ver")
    public String contacto(Model model) {
        model.addAttribute("contactenos", new Contactenos());
        model.addAttribute("view", "contacto/contacto_view");
        return "layout/layout";
    }

    @PostMapping("/guardar")
    public String guardarContacto(@ModelAttribute("contactenos") Contactenos contacto, RedirectAttributes redirect) {
        if (contactoService.guardarContacto(contacto) != null) {
            redirect.addFlashAttribute("tipo", "success");
            redirect.addFlashAttribute("mensaje", "¡Mensaje enviado exitosamente! Te responderemos pronto.");
        } else {
            redirect.addFlashAttribute("tipo", "error");
            redirect.addFlashAttribute("mensaje", "Error al enviar el mensaje. Por favor, inténtalo de nuevo.");
        }
        return "redirect:/contacto/ver";
    }

    @GetMapping("/reporte")
    public String reporte(Model model) {
        model.addAttribute("reportes", contactoService.listarReportes());
        model.addAttribute("view", "contacto/reporte_view");
        return "layout/layout";
    }

    @PostMapping("/enviar-respuesta")
    public String enviarRespuesta(
            @RequestParam("idReporte") Integer idReporte, // <-- Parámetro ya presente en tu código
            @RequestParam("destinatarioCorreo") String destinatarioCorreo,
            @RequestParam("asunto") String asunto,
            @RequestParam("cuerpo") String cuerpo,
            RedirectAttributes redirect
    ) {

        boolean exito = contactoService.enviarRespuesta(idReporte, destinatarioCorreo, asunto, cuerpo);

        if (exito) {
            redirect.addFlashAttribute("tipo", "success");
            redirect.addFlashAttribute("mensaje", "Respuesta enviada a " + destinatarioCorreo + " y consulta eliminada exitosamente.");
        } else {
            redirect.addFlashAttribute("tipo", "error");
            redirect.addFlashAttribute("mensaje", "Error al enviar la respuesta por correo o al eliminar la consulta.");
        }

        return "redirect:/contacto/reporte"; // Redirige a la vista de reportes
    }
}
