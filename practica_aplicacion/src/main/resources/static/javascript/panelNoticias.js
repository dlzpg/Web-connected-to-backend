document.addEventListener('DOMContentLoaded', function() {
    const noticias = document.querySelectorAll('.noticia');

    noticias.forEach(noticia => {
        noticia.addEventListener('mouseenter', function() {
            this.classList.add('hover');
        });

        noticia.addEventListener('mouseleave', function() {
            this.classList.remove('hover');
        });
    });
});