package com.btt_food.rest_food.services;

import com.btt_food.rest_food.models.Contactenos;
import com.btt_food.rest_food.repositories.ContactoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class ContactoService {

    private final ContactoRepository contactenosRepo;
    private final EmailService emailService;

    public List<Contactenos> listarReportes() {
        return contactenosRepo.findAll();
    }

    public Contactenos guardarContacto(Contactenos contacto) {
        // Validación de datos básicos, similar a las validaciones en UsuarioService
        Assert.notNull(contacto, "El objeto de contacto no puede ser nulo.");
        Assert.hasText(contacto.getNombre(), "El nombre no puede estar vacío.");
        Assert.hasText(contacto.getCorreo(), "El correo no puede estar vacío.");
        Assert.hasText(contacto.getMensaje(), "El mensaje no puede estar vacío.");

        try {
            Contactenos contactoGuardado = contactenosRepo.save(contacto);
            return contactoGuardado;
        } catch (Exception e) {
            // Manejo de la excepción y log (la lógica de UsuarioService retorna un int,
            // pero para un CRUD simple de una entidad se suele lanzar una excepción o retornar null)
            System.err.println("Error al guardar el mensaje de contacto: " + e.getMessage());
            return null;
        }
    }

    public boolean enviarRespuesta(Integer idReporte, String destinatarioCorreo, String asunto, String cuerpo) {

        // 1. Validaciones
        Assert.notNull(idReporte, "El ID del reporte no puede ser nulo para su eliminación.");
        Assert.hasText(destinatarioCorreo, "El correo de destino no puede ser nulo.");
        Assert.hasText(asunto, "El asunto no puede ser nulo.");
        Assert.hasText(cuerpo, "El cuerpo del mensaje no puede ser nulo.");

        try {
            // 2. Envío del Correo
            emailService.sendEmail(destinatarioCorreo, asunto, cuerpo);

            // 3. Eliminación del Reporte (Solo si el correo se envió sin errores)
            contactenosRepo.deleteById(idReporte);

            return true;
        } catch (Exception e) {
            System.err.println("Error al enviar la respuesta por correo y/o eliminar el reporte: " + e.getMessage());
            // Si algo falla (el correo o la eliminación), retornamos false
            return false;
        }
    }
}
