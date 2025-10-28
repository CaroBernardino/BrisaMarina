package com.btt_food.rest_food.repositories;

import com.btt_food.rest_food.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    //listar pedido
    public List<Pedido> findAll();

    //
}
