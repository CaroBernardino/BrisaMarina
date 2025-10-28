document.addEventListener('DOMContentLoaded', () => {
    const buttons = document.querySelectorAll('button[data-category]');
    const items = document.querySelectorAll('.row [data-category]');

    buttons.forEach(button => {
        button.addEventListener('click', () => {
            const category = button.dataset.category;

            items.forEach(item => {
                if (category === 'all' || item.dataset.category === category) {
                    item.style.display = '';
                } else {
                    item.style.display = 'none';
                }
            });

            // Cambiar estilo de los botones
            buttons.forEach(btn => btn.classList.remove('btn-principal', 'text-white'));
            buttons.forEach(btn => btn.classList.add('btn-outline-principal'));
            button.classList.add('btn-principal', 'text-white');
            button.classList.remove('btn-outline-principal');
        });
    });
});

document.addEventListener('DOMContentLoaded', () => {
    const buttons = document.querySelectorAll('button[data-category]');
    const items = document.querySelectorAll('tbody tr[data-category]');
    buttons.forEach(button => {
        button.addEventListener('click', () => {
            const category = button.dataset.category;
            items.forEach(item => {
                if (category === 'all' || item.dataset.category === category) {
                    item.style.display = '';
                } else {
                    item.style.display = 'none';
                }
            });
            buttons.forEach(btn => btn.classList.remove('btn-warning', 'active'));
            buttons.forEach(btn => btn.classList.add('btn-outline-secondary'));
            button.classList.remove('btn-outline-secondary');
            button.classList.add('btn-warning', 'active');
        });
    });
});

// Vista previa de imagen en Nuevo Plato
const imageContainer = document.getElementById('imageUploadContainer');
const imageInput = document.getElementById('imageInput');
const imagePreview = document.getElementById('imagePreview');

if(imageContainer){
    imageContainer.addEventListener('click', () => imageInput.click());
}

if(imageInput){
    imageInput.addEventListener('change', (e) => {
        const file = e.target.files[0];
        if(file){
            const reader = new FileReader();
            reader.onload = (e) => {
                imagePreview.src = e.target.result;
                imagePreview.style.display = 'block';
            }
            reader.readAsDataURL(file);
        }
    });
}

