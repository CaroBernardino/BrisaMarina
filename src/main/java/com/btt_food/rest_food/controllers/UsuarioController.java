package com.btt_food.rest_food.controllers;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.models.Usuario;
import com.btt_food.rest_food.services.UsuarioService;
import com.btt_food.rest_food.services.RolService;
import com.btt_food.rest_food.services.EstadoUsuarioService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/usuarios") //general y ver para la función especifico
@RequiredArgsConstructor
class UsuarioController {

    private final UsuarioService usuarioService;
    private final RolService rolService;
    private final EstadoUsuarioService estadoService;

    @GetMapping("/ver")
    public String home(Model model) {
        model.addAttribute("usuarios", usuarioService.findUsuariosActivos());
        model.addAttribute("nuevoUsuario", new Usuario()); // usuarop vacio para modal agregar usuario
        model.addAttribute("roles", rolService.listarRoles());        // lista de roles
        model.addAttribute("estados", estadoService.listarEstados());    // lista de estados
        model.addAttribute("view", "usuarios/usuarios_view");
        /* model.addAttribute("tipo","success"); prueba toast
        model.addAttribute("mensaje", "Se listan los usuarios");*/
        return "layout/layout";
    }

    @GetMapping("/verlogin")
    public String login(Model model) {
        if (!model.containsAttribute("usuarioRegistro")) {
            model.addAttribute("usuarioRegistro", new Usuario());
        }
        return "login/login_view";
    }

    //logica del ing jajaja
    @PostMapping("/crear")
    public String crearUsuario(@ModelAttribute("nuevoUsuario") Usuario usuario, RedirectAttributes redirect){ //redirect para toast

        switch (usuarioService.crear(usuario)) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Usuario creado exitosamente");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El usuario ya existe");
                break;
            case 3:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El correo ya existe");
                break;
                case 0:
                    redirect.addFlashAttribute("tipo", "error");
                    redirect.addFlashAttribute("mensaje", "Error al crear el usuario");
        }
        return "redirect:/usuarios/ver";
    }

   //login
   @PostMapping("/login")
   public String login(@RequestParam String username, @RequestParam String password, RedirectAttributes redirectAttributes, HttpSession session) {
       Usuario user = usuarioService.autenticarUsuario(username, password);
       if (user != null)
       {
           session.setAttribute("usuario", user);
           return "redirect:/home";
       } else {
           redirectAttributes.addFlashAttribute("tipo", "error");
           redirectAttributes.addFlashAttribute("mensaje", "Usuario o contraseña incorrectos");
           return "redirect:/usuarios/verlogin";

       }
   }

   //crear usaurio con rol cliente
    @PostMapping("/registro")
    public String registrarCliente(@ModelAttribute("usuarioRegistro") Usuario usuario, RedirectAttributes redirect){ //redirect para toast

        switch (usuarioService.crear(usuario)) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Cuenta creada exitosamente. Tu contraseña se ha enviado a tu correo.");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El nombre de usuario ya existe. Por favor, elige otro.");
                break;
            case 3:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El correo ya existe. Intenta iniciar sesión.");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al crear la cuenta. Intenta de nuevo.");
                break;
        }

        return "redirect:/usuarios/verlogin";// Redirige a la página de login después del registro
    }


   //controlador de editar un usuario
    @PostMapping("/editar")
    public String editarUsuario(@ModelAttribute("nuevoUsuario") Usuario usuario, RedirectAttributes redirect) {

        switch (usuarioService.editar(usuario)) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Usuario editado exitosamente");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El nombre de usuario ya está en uso por otro usuario");
                break;
            case 3:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "El correo ya está en uso por otro usuario");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al editar el usuario");
                break;
        }

        return "redirect:/usuarios/ver";
    }

    //obtener el id para cargar datod
    @GetMapping("/obtener/{id}")
    @ResponseBody
    public Usuario obtenerUsuario(@PathVariable("id") Integer id) {
        return usuarioService.buscarPorId(id); // Debes tener este método en tu service
    }

    //cambio de contraseña
    @PostMapping("/cambiarContrasena")
    public String cambiarContrasena(@RequestParam("idUsuario") Integer idUsuario,
                                    @RequestParam("currentPassword") String currentPassword,
                                    @RequestParam("newPassword") String newPassword,
                                    RedirectAttributes redirect) {

        int resultado = usuarioService.cambiarContrasena(idUsuario, currentPassword, newPassword);

        switch (resultado) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Contraseña actualizada correctamente");
                break;
            case 2:
                redirect.addFlashAttribute("tipo", "warning");
                redirect.addFlashAttribute("mensaje", "La contraseña actual es incorrecta");
                break;
            case 3:
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al actualizar la contraseña");
                break;
        }

        return "redirect:/usuarios/ver";
    }

    //dar de baja usuario
    @PostMapping("/darDeBaja")
    public String darDeBaja(@RequestParam("idUsuario") Integer idUsuario, RedirectAttributes redirect) {
        int resultado = usuarioService.darDeBaja(idUsuario);
        switch (resultado) {
            case 1:
                redirect.addFlashAttribute("tipo", "success");
                redirect.addFlashAttribute("mensaje", "Usuario dado de baja exitosamente");
                break;
            case 0:
            default:
                redirect.addFlashAttribute("tipo", "error");
                redirect.addFlashAttribute("mensaje", "Error al dar de baja el usuario");
                break;
        }
        return "redirect:/usuarios/ver";
    }

    //logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

}
