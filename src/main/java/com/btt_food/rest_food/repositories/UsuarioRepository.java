package com.btt_food.rest_food.repositories;

import com.btt_food.rest_food.models.EstadoUsuario;
import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.models.Usuario;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.query.Procedure;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository; /*hay que agregar*/

import java.util.Optional;
import java.time.LocalDateTime;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    //buscar usuario por nombre de usuario
    Optional<Usuario> findByUsuario(String usuario); //funciones Optional y List mas comunes

    //buscar usuario por correo
    Optional<Usuario> findByCorreo(String correo);

    //Buscar usuario por nombre
    List<Usuario> findByNombreContainsIgnoreCase(String nombre); //funciona como LIKE

    //Buscar usuario por rol.
    List<Usuario> findByRol(Rol rol);
    List<Usuario> findByRolId(Integer id);

    List<Usuario> findByRolAndEstadoUsuario(Rol rol, EstadoUsuario estadoUsuario);

    //Busscar usuarios registrados entre dos fechas
    List<Usuario> findByFechaRegistroBetween(LocalDateTime inicio, LocalDateTime fin);

    //Buscar usuario cuyo nombre empieza con un prefijo
    List<Usuario> findByNombreStartingWith(String prefijo);

    //Buscar usuario cuyo nombre termina con un sufijo
    List<Usuario> findByNombreEndingWith(String sufijo);

    //Buscar usuario por nombre del rol. Cambiar nombre a nombreRol
    List<Usuario> findByRolRol(String rol);

    //Buscar usuario por nombre del rol con JPQL
    @Query("SELECT u FROM Usuario u WHERE u.rol.rol = :rolNombre")
    List<Usuario> findByRolNombre(@Param("rolNombre") String rolNombre);

  //buscar usuario con nombre ron con SQL Nativo
    @Query(nativeQuery = true, value = "SELECT * FROM usuarios u join roles r on u.id_rol = r.id_rol where r.id_rol = :idRol")
    List<Usuario> findByRolIdSQL(@Param("idRol") Integer idRol);

    List<Usuario> findByEstadoUsuario(EstadoUsuario estadoUsuario);

    //devolver datos *función*, ejecutar algo *procedimientos almacenados*
    // llamar funcion de bd. devuelven datos
    /*@Query(nativeQuery = true, value = "SELECT * FROM obtener_usuarios_activos()")
    List<Usuario> obtenerUsuariosActivos();*/

    //llamar procedimiento de bd
    @Procedure(name = "eliminar_usuario_inactivos")
    void eliminarUsuariosInactivos();

    //List<Usuario> findEstadoUsuariobyid_estado_usuario(Integer idEstado);

    //List<Usuario> findEstadoUsuariobyestado();

    //verifica so existe para el servico
    Boolean existsByUsuario(String usuario);
    Boolean existsByCorreo(String correo);

    boolean existsByUsuarioAndIdNot(String usuario, Integer id);
    boolean existsByCorreoAndIdNot(String correo, Integer id);


    //listar usuario activos
    @Query("SELECT u FROM Usuario u WHERE u.estadoUsuario.id = 1")
    List<Usuario> findUsuariosActivos();

    //listar usuarios activos
    @Query("SELECT u FROM Usuario u WHERE u.estadoUsuario.id = 2")
    List<Usuario> findUsuariosInactivos();

}
