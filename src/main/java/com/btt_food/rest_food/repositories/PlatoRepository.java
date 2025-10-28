package com.btt_food.rest_food.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.btt_food.rest_food.models.Plato;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlatoRepository extends JpaRepository<Plato, Long> {
    // Buscar un plato por nombre
    Optional<Plato> findByNombre(String nombre);

    // Verificar existencia por nombre
    boolean existsByNombre(String nombre);

    // Buscar plato por ID
    Optional<Plato> findById(Integer id);
    
    // Verificar si existe un plato con el mismo nombre, excluyendo el actual
    boolean existsByNombreAndIdNot(String nombre, Integer id);
}
