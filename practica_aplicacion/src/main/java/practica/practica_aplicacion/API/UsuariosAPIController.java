package practica.practica_aplicacion.API;

import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import practica.practica_aplicacion.Usuarios.UserRepository;
import practica.practica_aplicacion.Usuarios.Usuario;

@RestController
@RequestMapping("/api/usuarios")
public class UsuariosAPIController {
    @Autowired
	private UserRepository userRepository;

	@PostMapping("/verificarEmail")
    public boolean verificarEmail(@RequestBody String email) {
        return userRepository.findByEmail(email) != null;
    }
	
    @GetMapping("/")
	public List<Usuario> getUsers() {
		return userRepository.findAll();
	}

    @GetMapping("/{id}")
	public ResponseEntity<Usuario> getUser(@PathVariable Long id) {
		Optional<Usuario> op =  userRepository.findById(id);
		if(op.isPresent()) {
			Usuario user = op.get();
			return new ResponseEntity<>(user, HttpStatus.OK);
		}else {
			return ResponseEntity.notFound().build();
		}
		
	}

    @PostMapping("/")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Usuario> createUser(@RequestBody Usuario user) {
		userRepository.save(user);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(user.getId()).toUri();
		return ResponseEntity.created(location).body(user);
	}

    @PutMapping("/{id}")
	public ResponseEntity<Usuario> updateUser(@PathVariable Long id, @RequestBody Usuario updatedUser) {
		Optional<Usuario> op = userRepository.findById(id);
		if (op.isPresent()) {

			updatedUser.setId(id);
			userRepository.save(updatedUser);
			return ResponseEntity.ok(updatedUser);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Usuario> deleteUser(@PathVariable Long id) {
		Optional<Usuario> op = userRepository.findById(id);
		if (op.isPresent()) {
			Usuario user = op.get();
			userRepository.deleteById(id);
			return ResponseEntity.ok(user);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PatchMapping("/{id}")
	public ResponseEntity<Usuario> patchUser(@PathVariable Long id, @RequestBody Map<String, Object> newUser){
		Optional<Usuario> op = userRepository.findById(id);
		if(op.isPresent()) {
			Usuario usuario = op.get();
			newUser.forEach((key, value) -> {
                switch (key) {
                    case "email":
						usuario.setEmail((String) value);
                        break;
                    case "userName":
						usuario.setUserName((String) value);
                        break;
					case "genre":
						usuario.setGenre((String) value);
						break;
					case "name":
						usuario.setName((String) value);
						break;
					case "password":
						usuario.setPassword((String) value);
                }
            });
            userRepository.save(usuario);
            return ResponseEntity.ok(usuario);
        } else {
            return ResponseEntity.notFound().build();
        }
	}
}