package com.btt_food.rest_food;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.models.Usuario;
import com.btt_food.rest_food.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletComponentScan;


import java.time.LocalDateTime;

@SpringBootApplication
@ServletComponentScan
public class RestFoodApplication {

    public static void main(String[] args) {
        SpringApplication.run(RestFoodApplication.class, args);
    }

}
