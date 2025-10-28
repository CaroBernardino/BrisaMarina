package com.btt_food.rest_food.services;

import com.btt_food.rest_food.models.Categoria;
import com.btt_food.rest_food.models.Plato;
import com.btt_food.rest_food.models.Usuario;
import com.btt_food.rest_food.repositories.CategoriaRepository;
import com.btt_food.rest_food.repositories.PlatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class PlatoService {
    private final PlatoRepository platoRepository;
    private final CategoriaRepository categoriaRepository;

    public List<Plato> listarPlatos() {
        return platoRepository.findAll();
    }

    // Agregar un plato
    public int crear(Plato plato, MultipartFile archivo) {
        // Verificar si ya existe otro plato con el mismo nombre (excluyendo el actual)
        if (platoRepository.existsByNombreAndIdNot(plato.getNombre(), plato.getId())) {
            return 2; // Ya existe otro plato con el mismo nombre
        }

        if (archivo != null && !archivo.isEmpty()) {
            try {
                // Obtener la extensión del archivo (.jpg, .png, etc.)
                String extension = archivo.getOriginalFilename()
                        .substring(archivo.getOriginalFilename().lastIndexOf("."));

                // **Usar el nombre del plato como nombre de archivo**
                // Se eliminan espacios y caracteres no válidos
                String nombreLimpio = plato.getNombre()
                        .trim()
                        .replaceAll("[^a-zA-Z0-9-_]", "_"); // reemplaza espacios o acentos por "_"

                String nombreArchivo = nombreLimpio + extension;

                // Ruta donde se guardará la imagen
                String ruta = "src/main/resources/static/imagenes/platos/";
                File directorio = new File(ruta);
                if (!directorio.exists()) {
                    directorio.mkdirs();
                }

                Path rutaArchivo = Paths.get(ruta + nombreArchivo);

                // Si ya existe una imagen con ese nombre, opcionalmente podrías borrarla o sobreescribirla
                Files.write(rutaArchivo, archivo.getBytes());

                // Asignar el nombre del archivo al objeto Plato
                plato.setFoto(nombreArchivo);

            } catch (IOException e) {
                e.printStackTrace();
                return 3; // Error al subir imagen
            }
        }

        platoRepository.save(plato);
        return 1; // Éxito
    }

    //editar plato
    public int editar(Plato plato) {
        // Buscar el plato original en la BD
        Optional<Plato> platoExistenteOpt = platoRepository.findById(plato.getId());

        if (!platoExistenteOpt.isPresent()) {
            return 0; // Plato no existe
        }

        Plato platoExistente = platoExistenteOpt.get();

        // Verificar si el nombre del plato ya existe en otro plato
        if (platoRepository.existsByNombreAndIdNot(plato.getNombre(), plato.getId())) {
            return 2; // Nombre del plato ya en uso
        }

        // Aquí puedes agregar más verificaciones si quieres (ejemplo: categoría, precio, etc.)

        // Actualizamos los campos editables
        platoExistente.setNombre(plato.getNombre());
        platoExistente.setDescripcion(plato.getDescripcion());
        platoExistente.setPrecio(plato.getPrecio());
        platoExistente.setCategoria(plato.getCategoria());
        // Puedes agregar más campos según sea necesario

        try {
            platoRepository.save(platoExistente);
            return 1; // Éxito
        } catch (Exception e) {
            return 0; // Error inesperado
        }
    }

    //dar de baja. Cambiar disponible a no disponible
    public int darDeBaja(Integer idPlato) {
        Optional<Plato> platoOptional = platoRepository.findById(idPlato);
        if (!platoOptional.isPresent()) {
            return 0; // Plato no existe
        }
        Plato plato = platoOptional.get();
        plato.setDisponible(false); // Cambia el estado a no disponible
        try {
            platoRepository.save(plato);
            return 1; // Éxito
        } catch (Exception e) {
            return 0; // Error al guardar
        }
    }

    //validar si categoria existe
    private void validarCategoria(Long categoriaId){
        Assert.notNull(categoriaId, "El id de la categoria no puede ser nulo");
        if (!categoriaRepository.existsById(categoriaId)){
            throw new IllegalArgumentException("La categoria no existe");
        }
    }


    //obtener plato por id
    public Plato obtenerPlatoPorId(Integer id){
        return platoRepository.findById(id).orElse(null);
    }

}
