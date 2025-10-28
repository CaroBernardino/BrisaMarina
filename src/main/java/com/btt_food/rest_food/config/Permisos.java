package com.btt_food.rest_food.config;

import org.springframework.stereotype.Component;
import com.btt_food.rest_food.models.Usuario;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@Component
@WebFilter("/*")
public class Permisos implements Filter{
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        SpringBeanAutowiringSupport.processInjectionBasedOnServletContext(this, filterConfig.getServletContext());
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request; //cacha los acceso ya sea get o post
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        HttpSession session = httpRequest.getSession(false);

        String path = httpRequest.getRequestURI();

        // Rutas públicas (sin necesidad de login)
        if (isPublicPath(path)) {
            chain.doFilter(request, response);
            return;
        }

        if (session != null && session.getAttribute("usuario") != null) {
            // Si está logueado, verificar si tiene acceso a la ruta
            if (hasAccess(path, session)) {
                chain.doFilter(request, response);
            } else {
                // No tiene permiso para la ruta
                httpResponse.sendRedirect(httpRequest.getContextPath() + "/acceso_denegado");
            }
        } else {
            // No está logueado, redirigir al login
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login");
        }

    }
    //rutas publicas
    private boolean isPublicPath(String path) {
        //permisos tabla, con modulos para hacerlo de forma dinamica.
        // Agrega aquí las rutas que deben ser públicas. si una falta no se muestra
        return path.startsWith("/resources")
                || path.startsWith("/static") //archivos publicos
                || path.startsWith("/css")
                || path.startsWith("/js")
                || path.startsWith("/imagenes")
                || path.equals("/") //ruta principal
                || path.endsWith("/login") //nombre de los metodos
                || path.endsWith("/logout")
                || path.endsWith("/acerca")
                || path.endsWith("/registro")
                || path.endsWith("/asistencia")
                || path.startsWith("/fontawesome")
                || path.startsWith("/contacto")     // 👈 permite /contacto/*
                || path.startsWith("/contactenos")
                | path.endsWith("/verlogin")
                | path.endsWith("/registro")
                ;

    }
    private boolean hasAccess(String path, HttpSession session) {
        Object usuarioObj = session.getAttribute("usuario");
        if (usuarioObj instanceof Usuario) {
            Usuario usuario = (Usuario) usuarioObj;
            String rol = usuario.getRol().getRol();

            // Rutas solo para ADMIN
            if (path.startsWith("/usuarios")) {
                return "Administrador".equals(rol);
            }
        }
        return true; // El resto de rutas protegidas solo requieren login
    }

    @Override
    public void destroy() {}
}
