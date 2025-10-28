package com.btt_food.rest_food.services;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.repositories.EstadoUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class EstadoUsuarioService {
    private final EstadoUsuarioRepository estadoUsuarioRepository;

    @Transactional(readOnly = true)
    public List<EstadoUsuario> listarEstados() {
        return estadoUsuarioRepository.findAll();
    }

    // obtener estado por id
    public EstadoUsuario obtenerEstadoPorId(Integer id) {
        return estadoUsuarioRepository.findById(id).orElse(null);
    }
}
