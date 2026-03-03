package practica.practica_aplicacion.Web;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import practica.practica_aplicacion.Juegos.GamesRepository;
import practica.practica_aplicacion.Juegos.Game;
 
@Controller
public class GamesWebController {

	@Autowired
	private GamesRepository gamesRepository;
	
	@GetMapping("/todosJuegos")
	public String getAllGames(Model model) {
		model.addAttribute("games", gamesRepository.findAllByOrderByTitleAsc());
		return "todosJuegos";
	}

	@GetMapping("/anadirjuegos")
	public String addGame(Model model) {
		return "anadir_juegos";
	}
	
	@PostMapping("/crearjuego")
	public String createGame(Game game) {
		game.newGame();
		gamesRepository.save(game);
		return "redirect:/todosJuegos";
	}

	@GetMapping("/juegos/{id}")
	public String showGame(Model model, @PathVariable Long id) {	
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent()) {
			Game game = op.get();
			model.addAttribute("game", game);
			return "mostrarJuego";
		}else {
			return "principal";
		}
		
	}

	@PostMapping("/actualizarjuego/{id}")
	public String updateGame(Game game, @PathVariable Long id) {
		game.setId(id);
		gamesRepository.deleteById(id);
		game.newGame();
		gamesRepository.save(game);
		return "redirect:/todosJuegos";
	}

	@GetMapping("/deletejuego/{id}")
	public String deleteGame(@PathVariable Long id) {	
		Optional<Game> op = gamesRepository.findById(id);
		if(op.isPresent())
			gamesRepository.deleteById(id);
		return "redirect:/todosJuegos";
	}

	@ExceptionHandler({ResponseStatusException.class, BindException.class})
    public ModelAndView handleException(Exception ex){
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("message");
		modelAndView.addObject("error", true);

		if(ex instanceof ResponseStatusException){
			ResponseStatusException resExp = (ResponseStatusException) ex;
			modelAndView.addObject("message", resExp.getReason());
		}else if(ex instanceof BindException){
			modelAndView.addObject("message", "Field 'year' must be a number");
		}else{
			modelAndView.addObject("message", ex.getMessage());
		}

        return modelAndView;
    }
}