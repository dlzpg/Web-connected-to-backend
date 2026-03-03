//localStorage.removeItem('mail');
//localStorage.removeItem('admin');
document.addEventListener('DOMContentLoaded', function() {
  var mail;
  var admin;

  var iniciarsesionform = document.getElementById('iniciosesionform');
  if(iniciarsesionform!= null){
    iniciarsesionform.addEventListener('submit', function(event){
        if (!validarCampos()) {
            alert('Se introdujo mal el email o la contrase\u00F1a.');
            localStorage.removeItem('mail');
            localStorage.removeItem('admin');
            event.preventDefault();
        } else {
            localStorage.setItem('mail', mail);
            localStorage.setItem('admin', admin);
            console.log(localStorage.getItem('mail'));
        }
    });
  }

  function verificarEmail(email) {
    return fetch('/verificarEmail', {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json'
      },
      body: JSON.stringify({ email: email })
    })
    .then(response => response.json())
    .then(data => {
      return data;
    })
    .catch(error => {
      console.error('Error al verificar el email:', error);
      return false;
    });
  }
  function validarCampos() {
      var campos = document.querySelectorAll('#iniciosesionform [required]');
      for (var i = 0; i < campos.length; i++) {
          if (!campos[i].value) {
              return false;
          }
      }
      
      mail = campos[0].value;
      admin = mail.includes('@soyadmin.es');
      return verificarEmail(mail);
  }


  var mail = localStorage.getItem('mail');
  const estadoSesion = document.getElementById('iniciar_sesion');
  if (mail !== null) {
      estadoSesion.innerHTML = null;
      var enlacePerfil = document.createElement('a');
      enlacePerfil.id = 'mostrarUsuario';
      enlacePerfil.textContent = 'Perfil';
      enlacePerfil.href = '/redireccionarUsuario/' + mail ;
      estadoSesion.appendChild(enlacePerfil);
      var enlaceLista = document.createElement('a');
      enlaceLista.href = '/miLista/'+ mail;
      enlaceLista.textContent = 'Mis Juegos';
      estadoSesion.appendChild(enlaceLista);
  } else {
      estadoSesion.innerHTML = '<a href="/iniciarSesion">Iniciar sesi\u00F3n</a>';
  }


  var divAnadir = document.getElementById('boton-anadir');
  var idJ = divAnadir.getAttribute("data-id");
  if(mail!==null){
    var anadirLista = document.createElement('a');
    anadirLista.id = 'botonAnadir';
    anadirLista.textContent = 'A\u00F1adir a mi lista';
    anadirLista.href = '/anadirMiLista/' + mail + "/" + idJ ;
    divAnadir.appendChild(anadirLista);
  }
/*
  const newJueg = document.getElementById('boton');
  if(admin && newJueg!=null) {
    var enlaceLista = document.createElement('a');
    enlaceLista.href = '/anadirjuegos';
    enlaceLista.textContent = 'A\u00F1adir';
    enlaceLista.className = "boton_anadir";
    newJueg.appendChild(enlaceLista);
  }

  const borrJueg = document.getElementById('botonBorrar');
  if (admin && borrJueg!=null) {
    var partes = window.location.href.split('/');
    var idJu = partes[partes.length - 1];
    var enlaceLista = document.createElement('a');
    enlaceLista.id = "boton";
    enlaceLista.href = '/deletejuego/'+ idJu;
    enlaceLista.textContent = 'Borrar';
    borrJueg.appendChild(enlaceLista);
  }

  const botActu = document.getElementById('botonActualizar');
  if (admin && botActu!=null){
    var enlaceLista = document.createElement('button');
    enlaceLista.id = "boton";
    enlaceLista.type= "submit";
    enlaceLista.textContent = 'Actualizar';
    botActu.appendChild(enlaceLista);
  }

  const newNoti = document.getElementById('noticiaNueva');
  if (admin) {
    var enlaceLista = document.createElement('a');
    enlaceLista.href = '/anadirnoticias';
    enlaceLista.textContent = 'A\u00F1adir';
    enlaceLista.className = "boton_anadir";
    newNoti.appendChild(enlaceLista);
  }

  const borrNot = document.getElementById('borrarNoticia');
  if (admin && borrNot!=null) {
    var partes = window.location.href.split('/');
    var idN = partes[partes.length - 1];
    var enlaceLista = document.createElement('a');
    enlaceLista.id = "boton";
    enlaceLista.href = '/deletenoticia/'+ idN;
    enlaceLista.textContent = 'Borrar';
    borrNot.appendChild(enlaceLista);
  }

  const actuNoti = document.getElementById('actualizarNoticia');
  if (admin && actuNoti!= null) {
    var enlaceLista = document.createElement('button');
    enlaceLista.id = "boton";
    enlaceLista.type= "submit";
    enlaceLista.textContent = 'Actualizar';
    actuNoti.appendChild(enlaceLista);
  }*/
});


document.addEventListener('DOMContentLoaded', function() {
  var enlace = document.getElementById('botonBorrarU');

  enlace.addEventListener('click', function(){
    localStorage.removeItem('mail');
    localStorage.setItem('admin', false);
  })
  var enlace2 = document.getElementById('botonBorraru');

  enlace2.addEventListener('click', function(){
    localStorage.removeItem('mail');
    localStorage.setItem('admin', false);
  })
});



document.addEventListener('DOMContentLoaded', function() {
    var admin = localStorage.getItem('admin');
    const enlace = document.getElementById('anadirJuegos');
    if (admin === 'true') {
      var enlaceLista = document.createElement('a');
      enlaceLista.href = '/anadirjuegos';
      enlaceLista.textContent = 'A\u00F1adir';
      enlaceLista.className = "boton_anadir";
      enlace.appendChild(enlaceLista);
    }

  
});

document.addEventListener('DOMContentLoaded', function() {
  var admin = localStorage.getItem('admin');
  var mail = localStorage.getItem('mail');
  const enlace = document.getElementById('noticiaNueva');
  if (admin === 'true') {
    var enlaceLista = document.createElement('a');
    enlaceLista.href = '/anadirnoticias/' + mail;
    enlaceLista.textContent = 'A\u00F1adir';
    enlaceLista.className = "boton_anadir";
    enlace.appendChild(enlaceLista);
  }


});

document.addEventListener('DOMContentLoaded', function() {
  const enlace = document.getElementById('botonBorrar');
  var admin = localStorage.getItem('admin');

  if (admin === 'true') {
    var partes = window.location.href.split('/');
    var id = partes[partes.length - 1];
    var enlaceLista = document.createElement('a');
    enlaceLista.id = "boton";
    enlaceLista.href = '/deletejuego/'+ id;
    enlaceLista.textContent = 'Borrar';
    enlace.appendChild(enlaceLista);
  }


});

document.addEventListener('DOMContentLoaded', function() {
  const enlace = document.getElementById('botonActualizar');
  var admin = localStorage.getItem('admin');

  if (admin === 'true') {
    var enlaceLista = document.createElement('button');
    enlaceLista.id = "boton";
    enlaceLista.type= "submit";
    enlaceLista.textContent = 'Actualizar';
    enlace.appendChild(enlaceLista);
  }


});

document.addEventListener('DOMContentLoaded', function() {
  const enlace = document.getElementById('borrarNoticia');
  var admin = localStorage.getItem('admin');

  if (admin === 'true') {
    var partes = window.location.href.split('/');
    var id = partes[partes.length - 1];
    var enlaceLista = document.createElement('a');
    enlaceLista.id = "boton";
    enlaceLista.href = '/deletenoticia/'+ id;
    enlaceLista.textContent = 'Borrar';
    enlace.appendChild(enlaceLista);
  }


});

document.addEventListener('DOMContentLoaded', function() {
  const enlace = document.getElementById('actualizarNoticia');
  var admin = localStorage.getItem('admin');

  if (admin === 'true') {
    var enlaceLista = document.createElement('button');
    enlaceLista.id = "boton";
    enlaceLista.type= "submit";
    enlaceLista.textContent = 'Actualizar';
    enlace.appendChild(enlaceLista);
  }


});
