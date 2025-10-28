package com.btt_food.rest_food.services;

import lombok.RequiredArgsConstructor;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import com.btt_food.rest_food.repositories.UsuarioRepository;
import com.btt_food.rest_food.models.Usuario;
import com.btt_food.rest_food.repositories.RolRepository;
import com.btt_food.rest_food.models.Rol;
import com.btt_food.rest_food.repositories.EstadoUsuarioRepository;
import com.btt_food.rest_food.models.EstadoUsuario;

import org.springframework.util.Assert;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import com.btt_food.rest_food.services.EmailService;

@Service
@Transactional
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepo;
    private final RolRepository rolRepo;
    private final EstadoUsuarioRepository estadoRepo;
    private static String CHAR_POOL = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();
    private final EmailService emailService;
   // private final PasswordEncoder passwordEncoder;


    //crear logica del ing
    public int crear(Usuario usuario){
        //verificar que usuario no existe
        if (usuarioRepo.existsByUsuario(usuario.getUsuario())){
            return 2;
        }
        if (usuarioRepo.existsByCorreo(usuario.getCorreo())){
            return 3;
        }
        Integer idRol = usuario.getRol().getId();
        usuario.setRol(rolRepo.findById(idRol).get());
        usuario.setEstadoUsuario(estadoRepo.findById(1).get()); //enviamos estado activo
        usuario.setFechaRegistro(LocalDate.now()); //agregamos fecha
        String password = generarPassword();
        emailService.sendEmail(usuario.getCorreo(), "Contraseña generada", "Su contraseña es: " + password); //envia correo a gmail
        usuario.setContrasenha(BCrypt.hashpw(password, BCrypt.gensalt()));  //encripta la contraseña
        try {
            usuarioRepo.save(usuario);
            return 1;
        }
        catch (Exception e) {
            return 0;
        }
    }

    //editar usuario
    public int editar(Usuario usuario) {
        // Buscar el usuario original en la BD
        Optional<Usuario> usuarioExistenteOpt = usuarioRepo.findById(usuario.getId());

        if (!usuarioExistenteOpt.isPresent()) {
            return 0; // Usuario no existe
        }

        Usuario usuarioExistente = usuarioExistenteOpt.get();

        // Verificar si el nuevo nombre de usuario ya existe (en otro usuario)
        if (usuarioRepo.existsByUsuarioAndIdNot(usuario.getUsuario(), usuario.getId())) {
            return 2; // Nombre de usuario ya en uso
        }

        // Verificar si el nuevo correo ya existe (en otro usuario)
        if (usuarioRepo.existsByCorreoAndIdNot(usuario.getCorreo(), usuario.getId())) {
            return 3; // Correo ya en uso
        }

        // Actualizamos los campos editables
        usuarioExistente.setUsuario(usuario.getUsuario());
        usuarioExistente.setCorreo(usuario.getCorreo());
        usuarioExistente.setNombre(usuario.getNombre());
        usuarioExistente.setApellido(usuario.getApellido());
        usuarioExistente.setRol(usuario.getRol());
        //usuarioExistente.setEstadoUsuario(usuario.getEstadoUsuario());
        // Puedes agregar más campos según sea necesario, pero no toques la contraseña ni la fecha

        try {
            usuarioRepo.save(usuarioExistente);
            return 1; // Éxito
        } catch (Exception e) {
            return 0; // Error inesperado
        }
    }

    // Cambiar contraseña de un usuario
    public int cambiarContrasena(Integer idUsuario, String contrasenaActual, String nuevaContrasena) {
        // Buscar usuario por ID
        Optional<Usuario> usuarioOptional = usuarioRepo.findById(idUsuario);
        if (!usuarioOptional.isPresent()) {
            return 0; // Usuario no existe
        }

        Usuario usuario = usuarioOptional.get();

        // Verificar que la contraseña actual coincida
        if (!BCrypt.checkpw(contrasenaActual, usuario.getContrasenha())) {
            return 2; // Contraseña actual incorrecta
        }

        // Hashear la nueva contraseña y guardarla
        usuario.setContrasenha(BCrypt.hashpw(nuevaContrasena, BCrypt.gensalt()));
        try {
            usuarioRepo.save(usuario);
            return 1; // Éxito
        } catch (Exception e) {
            return 3; // Error al guardar
        }
    }

    //dar de baja usuario, pasar estado a inactivo
    public int darDeBaja(Integer idUsuario) {
        Optional<Usuario> usuarioOptional = usuarioRepo.findById(idUsuario);
        if (!usuarioOptional.isPresent()) {
            return 0; // Usuario no existe
        }
        Usuario usuario = usuarioOptional.get();
        usuario.setEstadoUsuario(estadoRepo.findById(2).get()); // Pasa el estado a inactivo
        try {
            usuarioRepo.save(usuario);
            return 1; // Éxito
        } catch (Exception e) {
            return 0; // Error al guardar
        }
    }

    public Usuario buscarPorId(Integer id) {
        return usuarioRepo.findById(id).orElse(null);
    }


    //función para actualizar usuario ADMINISTRADOR.
    public Usuario actualizarUsuario(Usuario usuario, Integer id){
        Assert.notNull(usuario, "El usuario no puede ser nulo");
        Assert.hasText(usuario.getUsuario(), "El usuario no puede estar vacio");
        Assert.hasText(usuario.getNombre(), "El nombre no puede estar bacio");
        Assert.hasText(usuario.getApellido(), "El apellidos no puede estar bacio");
        Assert.hasText(usuario.getCorreo(), "El correo no puede estar vacio");
        Assert.notNull(usuario.getRol(), "El id del rol no puede ser nulo");
        Assert.notNull(usuario.getEstadoUsuario(), "El id del estado no puede ser nulo");
        Assert.notNull(usuario.getFechaNacimiento(), "La fecha de nacimiento no puede ser nula");

        validarUsuario(usuario.getUsuario());
        validarCorreo(usuario.getCorreo());
        validarRol(usuario.getRol().getId());
        validarEstado(usuario.getEstadoUsuario().getId());

        Optional<Usuario> usuarioOptional = usuarioRepo.findByUsuario(usuario.getUsuario());
        Optional<Usuario> usuarioCorreo = usuarioRepo.findByCorreo(usuario.getCorreo());

        if (usuarioOptional.isPresent() && !usuarioOptional.get().getId().equals(id)) {
            throw new IllegalArgumentException("El usuario ya está en uso");
        }

        if (usuarioCorreo.isPresent() && !usuarioCorreo.get().getId().equals(id)) {
            throw new IllegalArgumentException("El correo ya está en uso");
        }

        Usuario usuarioActualizado = usuarioRepo.findById(id).get();
        usuarioActualizado.setUsuario(usuario.getUsuario());
        usuarioActualizado.setNombre(usuario.getNombre());
        usuarioActualizado.setApellido(usuario.getApellido());
        usuarioActualizado.setCorreo(usuario.getCorreo());
        usuarioActualizado.setRol(usuario.getRol());
        usuarioActualizado.setEstadoUsuario(usuario.getEstadoUsuario());
        usuarioActualizado.setFechaNacimiento(usuario.getFechaNacimiento());
        return usuarioRepo.save(usuarioActualizado);
    }

    // listar todos los usuarios.
    @Transactional(readOnly = true)
    public List<Usuario> findUsuariosActivos()
    {
        return usuarioRepo.findUsuariosActivos();
    }

    //Listar usuarios activos
    /*@Transactional(readOnly = true)
    public List<Usuario> listarUsuariosActivos() {
        //debe de ser el nombre osea como esta en el repositorio
        return usuarioRepo.findEstadoUsuariobyid_estado_usuario(1  );
    }*/

    //Buscar usuario por gmail
    @Transactional (readOnly = true)
    public Optional<Usuario> buscarUsuarioPorCorreo(String correo) {
        Assert.hasText(correo, "El correo no puede estar vacio");
        return usuarioRepo.findByCorreo(correo);
    }

    //Eliminar usuario. VOID porque no retorna nada.
    public void eliminarUsuario(Integer id) {
        Assert.notNull(id, "El id no puede ser nulo");
        if (!usuarioRepo.existsById(id)){
            throw new IllegalArgumentException("El usuario no existe");
        }
        usuarioRepo.deleteById(id);
    }


    //función validar si el usuario existe
    private void validarUsuario(String usuario){
        Assert.hasText(usuario, "El usuario no puede estar vacio");
        if (usuarioRepo.findByUsuario(usuario).isPresent()){
            throw new IllegalArgumentException("El usuario ya existe");
        }
    }

    //función validar si el correo existe.
    private void validarCorreo(String correo){
        Assert.hasText(correo, "El correo no puede estar vacio");
        if (usuarioRepo.findByCorreo(correo).isPresent()){
            throw new IllegalArgumentException("El correo ya existe");
        }
    }

    //funcion para valida si rol existe por ID.
    private void validarRol(Integer id){
        Assert.notNull(id, "El id del rol no puede ser nulo");
        if (!rolRepo.existsById(id)){
            throw new IllegalArgumentException("El rol no existe");
        }
    }

    //función validar si el estado existe por ID.
    private void validarEstado(Integer id){
        Assert.notNull(id, "El id del estado no puede ser nulo");
        if (!estadoRepo.existsById(id)){
            throw new IllegalArgumentException("El estado no existe");
        }
    }

    /* generar contraseña con random securtity
    public String generarContrasenha(int longitud ) {
        String caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        SecureRandom random = new SecureRandom();
        StringBuilder contrasenha = new StringBuilder();

        for (int i = 0; i < longitud; i++) {
            int index = random.nextInt(caracteres.length());
            contrasenha.append(caracteres.charAt(index));
        }
        return contrasenha.toString();
    }

    public String hashearContrasenha(String contrasenha) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(contrasenha.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Error al hashear la contraseña",e);
        }
    }*/

    //generar contraseña
    private static String generarPassword() {
        StringBuilder password = new StringBuilder(8);
        for (int i = 0; i < 8; i++) {
            int index = random.nextInt(CHAR_POOL.length());
            password.append(CHAR_POOL.charAt(index));
        }
        return password.toString();
    }

    //autenticar usuario
    public Usuario autenticarUsuario(String usuario, String contrasena){
        Optional<Usuario> usuarioOptional = usuarioRepo.findByUsuario(usuario);
        if(usuarioOptional.isPresent() && BCrypt.checkpw(contrasena, usuarioOptional.get().getContrasenha()) && usuarioOptional.get().getEstadoUsuario().getId() == 1){
            return usuarioOptional.get();
        }
        return null;
    }
}
