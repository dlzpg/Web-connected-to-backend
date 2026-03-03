package practica.practica_aplicacion.Web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.ModelAndView;

import practica.practica_aplicacion.Usuarios.UserRepository;
import practica.practica_aplicacion.Juegos.Game;
import practica.practica_aplicacion.Juegos.GamesRepository;
import practica.practica_aplicacion.Usuarios.Usuario;


@Controller
public class UsuarioWebController {

	@Autowired
	private GamesRepository gamesRepository;
	@Autowired
	private UserRepository userRepository;
    
	@GetMapping("/iniciarSesion")
	public String openUser() {
		return "inicioSesion";
	}

	@GetMapping("/registrosesion")
	public String newUser(Model model) {
		return "registroSesion";
	}

	@PostMapping("/crearusuario")
	public String newUser(Usuario user) {
		userRepository.save(user);
		return "redirect:/";
	}

	@PostMapping("/iniciousuario")
	public String openUser(@RequestParam ("email") String email, @RequestParam ("password") String password) {	
		Usuario user = userRepository.findByEmail(email);
			if (user.validity(password)) {
				return "redirect:/";
			}
		return "inicioSesion";
	}

	/*@GetMapping("/mostrarUsuario")
	public String perfilEnlace(@RequestParam String usuario) {
		return ;
	}*/
	@GetMapping("/redireccionarUsuario/{email}")
	public String searchUser(Model model, @PathVariable String email) {
		Usuario op =  userRepository.findByEmail(email);
		if (op!=null) {
			return "/mostrarUsuario/"+op.getId();
		} else {
			return "redirect:/";
		}
	}
	@GetMapping("/mostrarUsuario/{id}")
	public String showUser(Model model, @PathVariable Long id) {
		Optional<Usuario> op =  userRepository.findById(id);
		if (op.isPresent()) {
			Usuario user = op.get();
			model.addAttribute("usuario", user);
			return "mostrarUsuario";
		} else {
			return "redirect:/";
		}
	}

	/*@GetMapping("/miLista")
	public String misJuegosEnlace(@RequestParam String param) {

		return ;
	}*/

	@PostMapping("/actualizarusuario/{id}")
	public String updateUser(Usuario user,@PathVariable Long id) {
		user.setId(id);
		userRepository.deleteById(id);
		userRepository.save(user);
		return "redirect:/";
	}
	@GetMapping("/cerrarSesion")
	public String cerrarSesion() {
		return "redirect:/";
	}

	@GetMapping("/deleteusuario/{id}")
	public String deleteusuario(@PathVariable Long id) {
		userRepository.deleteById(id);
		return "redirect:/";
	}
	
	@GetMapping("/miLista/{mail}")
	public String mostrarLista(Model model, @PathVariable String mail) {
		Usuario user = userRepository.findByEmail(mail);
		if (user!= null) {
			model.addAttribute("juegos", user.getGames());
			return "miLista";
		} else {
			return "redirect:/";
		}
	}

	@GetMapping("/anadirMiLista/{mail}/{id}")
	public String anadirLista(Model model,@PathVariable String mail, @PathVariable Long id){
		Usuario user = userRepository.findByEmail(mail);
		if (user!= null) {
			List<Game> juegos = user.getGames();
			Game gameId = gamesRepository.findById(id).get();
			if(!juegos.contains(gameId) && gameId!= null){
				juegos.add(gameId);
				user.insertGame(gameId);
				userRepository.deleteById(user.getId());
				userRepository.save(user);
				model.addAttribute("games", gamesRepository.findAll());
				return "todosJuegos";
			}else{
				return "mostrarJuego";
			}
		} else {
			return "redirect:/";
		}
	}

	@GetMapping("/miLista/{mail}/juego/{id}")
	public String showGame(Model model, @PathVariable Long id, @PathVariable String mail) {	
		Optional<Game> op =  gamesRepository.findById(id);
		if(op.isPresent()) {
			Game game = op.get();
			model.addAttribute("game", game);
			return "mostrarJuegoMiLista";
		}else {
			return "principal";
		}
		
	}

	@GetMapping("/miLista/{mail}/borrarJuego/{id}")
	public String deleteGameLista(Model model, @PathVariable Long id, @PathVariable String mail){
		Usuario user = userRepository.findByEmail(mail);
		if (user!= null) {
			Game game =  gamesRepository.findById(id).get();
			user.deleteGame(game);
			userRepository.deleteById(user.getId());
			userRepository.save(user);
			model.addAttribute("juegos", user.getGames());
			return "/miLista/"+mail;
		}else{
			return "redirect:/";
		}
	}

	/* HAY QUE CONECTAR

	/miLista -- redirijir a miLista mediante el boton del header · conecta a miLista
	
	/miLista/borrarJuego/{id} -- borrar un juego de la List del usuario · conecta a miLista
	
	*/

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
