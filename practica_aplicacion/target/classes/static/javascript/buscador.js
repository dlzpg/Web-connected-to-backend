document.addEventListener('keyup', e=> {
    if (e.target.matches("#buscadorJuegos")){
        const searchTerm = e.target.value.toLowerCase();
        document.querySelectorAll(".mostrador").forEach(juego => {
            const juegoTitle = juego.textContent.toLowerCase();
            if (juegoTitle.includes(searchTerm)) {
                juego.parentNode.style.display = "block";
            } else {
                juego.parentNode.style.display = "none";
            }
        });
    }
});

document.addEventListener('keyup', e=> {
    if (e.target.matches("#buscadorNoticias")){
        const searchTerm = e.target.value.toLowerCase();
        document.querySelectorAll(".mostrador").forEach(juego => {
            const juegoTitle = juego.textContent.toLowerCase();
            if (juegoTitle.includes(searchTerm)) {
                juego.parentNode.style.display = "block";
            } else {
                juego.parentNode.style.display = "none";
            }
        });
    }
});