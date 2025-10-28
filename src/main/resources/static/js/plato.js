$(document).ready(function () {
    $('.btn-editar').click(function () {
        const platoId = $(this).data('id');

        $.ajax({
            url: '/menu/obtener/' + platoId,
            method: 'GET',
            success: function (plato) {
                $('#editarId').val(plato.id);
                $('#editarNombre').val(plato.nombre);
                $('#editarPrecio').val(plato.precio);
                $('#editarDescripcion').val(plato.descripcion);
                $('#editarCategoria').val(plato.categoria.id);
                $('#editarDisponible').prop('checked', plato.disponible);

                $('#editarPlatoModal').modal('show');
            },
            error: function () {
                alert('Error al obtener los datos del plato.');
            }
        });
    });

    $('#eliminarModal').on('show.bs.modal', function (event) {
        const button = $(event.relatedTarget);
        const platoId = button.data('id');
        $('#idPlatoEliminar').val(platoId);
    });
});
