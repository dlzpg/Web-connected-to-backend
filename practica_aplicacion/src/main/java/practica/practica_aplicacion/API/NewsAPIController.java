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

import practica.practica_aplicacion.News.News;
import practica.practica_aplicacion.News.NewsRepository;
 
@RestController
@RequestMapping("/api/noticias")
public class NewsAPIController {
    @Autowired
	private NewsRepository newsRepository;

    @GetMapping("/")
	public List<News> getNews() {
		return newsRepository.findAll();
	}

	@GetMapping("/{id}")
	public ResponseEntity<News> getNews(@PathVariable Long id) {
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) {
			News news = op.get();
			return new ResponseEntity<>(news, HttpStatus.OK);
		}else {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping("/")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<News> createNews(@RequestBody News news) {
		newsRepository.save(news);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").buildAndExpand(news.getId()).toUri();
		return ResponseEntity.created(location).body(news);
	}

	@PutMapping("/{id}")
	public ResponseEntity<News> updateNews(@PathVariable Long id, @RequestBody News updatedCompany) {
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) {
			updatedCompany.setId(id);
			newsRepository.save(updatedCompany);
			return ResponseEntity.ok(updatedCompany);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<News> deleteNews(@PathVariable Long id) {
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) {
			News news = op.get();
			newsRepository.deleteById(id);
			return ResponseEntity.ok(news);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@PatchMapping("/{id}")
	public ResponseEntity<News> patchNews(@PathVariable Long id, @RequestBody Map<String, Object> newNews){
		Optional<News> op = newsRepository.findById(id);
		if(op.isPresent()) {
			News news = op.get();
			newNews.forEach((key, value) -> {
                switch (key) {
                    case "title":
						news.setTitle((String) value);
                        break;
                    case "game":
                        news.setGame((String) value);
                        break;
					case "company":
						news.setCompany((String) value);
						break;
					case "content":
						news.setContent((String) value);
						break;
					case "year":
						LocalDate newDate = LocalDate.parse((String) value);
						news.setYear(newDate);
						break;
					case "photo":
						news.setPhoto((String) value);
                }
            });
            newsRepository.save(news);
            return ResponseEntity.ok(news);
        } else {
            return ResponseEntity.notFound().build();
        }
	}
}
