package practica.practica_aplicacion.Web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import practica.practica_aplicacion.Juegos.GamesRepository;

@Controller
public class WebController {
    
    @Autowired
	private GamesRepository gamesRepository;


    @GetMapping("/")
	public String mostrarJuegosCompania(Model model) {

		model.addAttribute("gamesN", gamesRepository.findByNewGame(true));
		model.addAttribute("gamesA", gamesRepository.findByGenre("accion"));
        model.addAttribute("gamesS", gamesRepository.findByGenre("suspense"));
		model.addAttribute("gamesM", gamesRepository.findByGenre("miedo"));
		
		return "paginaPrincipal";
	}

    @GetMapping("/home")
	public String home() {
		return "redirect:/";
	}


}
