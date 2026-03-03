//animation for buttons
var boton = document.getElementById("boton");
function pressButton() {
  boton.style.transition = "transform 0.1s";
  boton.style.transform = "scale(0.9)";
}
function restoreButton() {
  boton.style.transition = "transform 0.1s";
  boton.style.transform = "scale(1)";
}
boton.addEventListener("click", function() {
  pressButton();

  setTimeout(restoreButton, 100);
});


//animation for links
var enlace = document.getElementById("enlace");
function pressLink() {
  enlace.style.transition = "transform 0.1s";
  enlace.style.transform = "scale(0.9)";
}
function restoreLink() {
  enlace.style.transition = "transform 0.1s";
  enlace.style.transform = "scale(1)";
}
enlace.addEventListener("click", function() {
  pressLink();
  setTimeout(restoreLink, 100);
});