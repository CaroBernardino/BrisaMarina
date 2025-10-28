package com.btt_food.rest_food.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.btt_food.rest_food.models.EstadoReserva;
import org.springframework.stereotype.Repository;

@Repository
public interface EstadoReservaRepository extends JpaRepository<EstadoReserva, Long> {
}
