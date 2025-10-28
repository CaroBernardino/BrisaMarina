package com.btt_food.rest_food.repositories;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.models.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolRepository extends JpaRepository<Rol, Integer> {
    // Método para buscar un rol por su nombre
    Optional<Rol> findByRol(String rol);

    // Método para verificar si un rol existe por su nombre
    Boolean existsByRol(String rol);
}
