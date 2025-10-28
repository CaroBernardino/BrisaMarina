package com.btt_food.rest_food.repositories;

import com.btt_food.rest_food.models.Reservacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ReservacionRepository extends JpaRepository<Reservacion, Long> {
}
