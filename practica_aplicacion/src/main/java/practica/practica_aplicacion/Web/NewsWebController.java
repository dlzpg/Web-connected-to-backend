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

import practica.practica_aplicacion.Juegos.Game;
import practica.practica_aplicacion.Juegos.GamesRepository;
import practica.practica_aplicacion.News.News;
import practica.practica_aplicacion.News.NewsRepository;
import practica.practica_aplicacion.Usuarios.UserRepository;

@Controller
public class NewsWebController {
    @Autowired
	private NewsRepository newsRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private GamesRepository gamesRepository;
	
	@GetMapping("/noticias")
	public String allNews(Model model) {
		model.addAttribute("noticia", newsRepository.findAll());
		return "noticias";
	}

	@GetMapping("/anadirnoticias/{email}")
	public String addNews(Model model,@PathVariable String email) {
		return "anadir_noticias";
	}

	@PostMapping("/crearnoticia/{email}")
	public String createNews(News news,@PathVariable String email) {
		
		news.setUser(userRepository.findByEmail(email));
		Game game = gamesRepository.findByTitle(news.getGame());
		if(game!=null){
			news.setRealGame(game);
		}
		newsRepository.save(news);
		return "redirect:/noticias";
	}

	@GetMapping("/noticias/{id}")
	public String showNoticia(Model model, @PathVariable Long id) {	
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) {
			News news = op.get();
			model.addAttribute("new", news);
			return "mostrarNoticia";
		}else {
			return "principal";
		}
		
	}
	@PostMapping("/actualizarnoticia/{id}")
	public String updateNoticia(News news, @PathVariable Long id) {
		news.setId(id);
		newsRepository.deleteById(id);
		newsRepository.save(news);
		return "redirect:/noticias";
	}

	@GetMapping("/deletenoticia/{id}")
	public String deleteNoticia(@PathVariable Long id) {	
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) 
			newsRepository.deleteById(id);
		return "redirect:/noticias";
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
