package com.btt_food.rest_food.repositories;

import com.btt_food.rest_food.models.Contactenos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContactoRepository extends JpaRepository<Contactenos, Integer> {
    Optional<Contactenos> findByCorreo(String correo);
}

