package com.btt_food.rest_food.services;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.repositories.EstadoUsuarioRepository;
import com.btt_food.rest_food.repositories.RolRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class RolService {

    private final RolRepository rolRepo;

    @Transactional(readOnly = true)
    public List<Rol> listarRoles() {
        return rolRepo.findAll();
    }

    // obtener rol por id
    public Rol obtenerRolPorId(Integer id) {
        return rolRepo.findById(id).orElse(null);
    }

    public int crearRol(Rol rol) {
        // Verificar que el rol no exista
        if (rolRepo.existsByRol(rol.getRol())) {
            return 2; // Rol ya existe
        }

        try {
            rolRepo.save(rol);
            return 1; // Éxito
        } catch (Exception e) {
            // Loguear la excepción si fuera necesario
            // e.printStackTrace();
            return 0; // Error inesperado
        }
    }
}
