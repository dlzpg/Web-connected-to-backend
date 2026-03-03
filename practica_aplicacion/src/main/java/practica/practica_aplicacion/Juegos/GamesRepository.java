package practica.practica_aplicacion.Juegos;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface GamesRepository extends JpaRepository<Game, Long>{

	List<Game> findByGenre(String genre);
    List<Game> findByNewGame(boolean newGame);
    Game findByTitle(String title);
    List<Game> findAllByOrderByTitleAsc();
}