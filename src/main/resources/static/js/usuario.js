$(document).ready(function() {
    const userId = $(this).data('id');
    console.log("User ID:", userId);
    $('.btn-editar').click(function() {
        const userId = $(this).data('id');

        $.ajax({
            url: '/usuarios/obtener/' + userId,
            method: 'GET',
            success: function(usuario) {
                // Llenar el modal
                $('#edit-id').val(usuario.id);
                $('#edit-usuario').val(usuario.usuario);
                $('#edit-correo').val(usuario.correo);
                $('#edit-nombre').val(usuario.nombre);
                $('#edit-apellido').val(usuario.apellido);

                // Formatear fecha para input type="date"
                const fecha = new Date(usuario.fechaNacimiento);
                const yyyy = fecha.getFullYear();
                const mm = String(fecha.getMonth() + 1).padStart(2, '0');
                const dd = String(fecha.getDate()).padStart(2, '0');
                $('#edit-fechaNacimiento').val(`${yyyy}-${mm}-${dd}`);

                $('#edit-sexo').val(usuario.sexo);
                $('#edit-rol').val(usuario.rol.id);
                //$('#edit-estado').val(usuario.estadoUsuario.id);
            },
            error: function(err) {
                alert('Error al obtener datos del usuario');
            }
        });
    });

    // Modal Cambiar Contraseña
    $('.btn-editar-password').click(function() {
        const userId = $(this).data('id'); // obtiene el valor de data-id
        $('#idUsuario').val(userId);       // lo coloca en el input oculto
    });

    $('#eliminarModal').on('show.bs.modal', function (event) {
        const button = $(event.relatedTarget);
        const userId = button.data('id');
        $('#idUsuarioEliminar').val(userId);
    });

    $('#guardarPasswordBtn').click(function(e) {
        e.preventDefault();

        const newPassword = $('#newPassword').val();
        const confirmPassword = $('#confirmPassword').val();

        if (newPassword !== confirmPassword) {
            alert("La nueva contraseña y su confirmación no coinciden.");
            return;
        }

        // Enviar el formulario
        $('#editPasswordForm').submit();
    });
});
