package practica.practica_aplicacion.API;

import java.net.URI;
import java.time.LocalDate;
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

import practica.practica_aplicacion.Juegos.GamesRepository;
import practica.practica_aplicacion.Juegos.Game;

@RestController
@RequestMapping("/api/juegos")
public class GamesAPIController {
    
	@Autowired
	private GamesRepository gamesRepository;

    @GetMapping("/")
	public List<Game> getgames() {
		return gamesRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<Game> getgame(@PathVariable Long id) {
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent()) {
			Game game = op.get();
			return new ResponseEntity<>(game, HttpStatus.OK);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping("/")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<Game> creategame(@RequestBody Game game) {
		gamesRepository.save(game);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(game.getId()).toUri();
		return ResponseEntity.created(location).body(game);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Game> updategame(@PathVariable Long id, @RequestBody Game updatedgame) {
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent()) {
			updatedgame.setId(id);
			gamesRepository.save(updatedgame);
			return ResponseEntity.ok(updatedgame);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Game> deletegame(@PathVariable Long id) {
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent()) {
			Game game = op.get();
			gamesRepository.deleteById(id);
			return ResponseEntity.ok(game);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PatchMapping("/{id}")
	public ResponseEntity<Game> patchGame(@PathVariable Long id, @RequestBody Map<String, Object> newGame){
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent()) {
			Game game = op.get();
			newGame.forEach((key, value) -> {
                switch (key) {
                    case "title":
                        game.setTitle((String) value);
                        break;
                    case "genre":
                        game.setGenre((String) value);
                        break;
					case "description":
						game.setDescription((String) value);
						break;
					case "company":
						game.setCompany((String) value);
						break;
					case "image":
						game.setImage((String) value);
						break;
					case "year":
						LocalDate newDate = LocalDate.parse((String) value);
						game.setYear(newDate);
                }
            });
            gamesRepository.save(game);
            return ResponseEntity.ok(game);
        } else {
            return ResponseEntity.notFound().build();
        }
	}
}