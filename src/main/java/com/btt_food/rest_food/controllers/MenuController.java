package com.btt_food.rest_food.controllers;

import com.btt_food.rest_food.models.Categoria;
import com.btt_food.rest_food.models.Plato;
import com.btt_food.rest_food.models.Usuario;
import com.btt_food.rest_food.services.PlatoService;
import com.btt_food.rest_food.services.CategoriaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/menu") // ruta específica para este controlador
@RequiredArgsConstructor
public class MenuController {

    private final PlatoService platoService;
    private final CategoriaService categoriaService;

    @GetMapping("/ver")
    public String menu(Model model) {
        // Agregamos los datos de los platos para la vista
        model.addAttribute("platos", platoService.listarPlatos());
        model.addAttribute("view", "menu/menu_view"); // plantilla específica para el contenido

        return "layout/layout"; // layout principal
    }

    @GetMapping("/mantenimiento")
    public String mantenimiento(Model model) {
        model.addAttribute("platos", platoService.listarPlatos());
        model.addAttribute("view", "menu/mantenimiento_view"); // plantilla específica para el contenido
        model.addAttribute("categorias", categoriaService.listarCategoria());        // lista las cateogiras
        model.addAttribute("nuevoPlato", new Plato()); // usuarop vacio para modal agregar usuario
        return "layout/layout"; // layout principal♠
    }

    //crear plato
    @PostMapping("/crear")
    public String crear(@ModelAttribute("nuevoPlato") Plato plato,
                        @RequestParam("archivo") MultipartFile archivo,
                        RedirectAttributes redirectAttributes) {

        int resultado = platoService.crear(plato, archivo);

        if (resultado == 1) {
            redirectAttributes.addFlashAttribute("mensaje", "Plato creado exitosamente");
        } else if (resultado == 2) {
            redirectAttributes.addFlashAttribute("error", "El plato ya existe");
        } else {
            redirectAttributes.addFlashAttribute("error", "No se pudo crear el plato");
        }

        return "redirect:/menu/mantenimiento";
    }
    //obtener el plato
    @GetMapping("/obtener/{id}")
    @ResponseBody
    public Plato obtenerPlato(@PathVariable Integer id) {
        return platoService.obtenerPlatoPorId(id);
    }


    @PostMapping("/editar")
    public String editarPlato(@ModelAttribute("nuevoPlato") Plato plato, RedirectAttributes redirect) {

        int resultado = platoService.editar(plato);

        switch (resultado) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Plato editado exitosamente");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El nombre del plato ya está en uso por otro plato");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al editar el plato");
                break;
        }

        return "redirect:/menu/mantenimiento";
    }

    //dar de baja
    @PostMapping("/darDeBaja")
    public String darDeBaja(@RequestParam("idPlato") Integer idPlato, RedirectAttributes redirect) {
        int resultado = platoService.darDeBaja(idPlato);
        switch (resultado) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Plato dado de baja exitosamente");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al dar de baja el plato");
                break;
        }
        return "redirect:/menu/mantenimiento";
    }

}
