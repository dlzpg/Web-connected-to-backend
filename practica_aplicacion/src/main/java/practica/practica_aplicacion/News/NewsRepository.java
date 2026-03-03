package practica.practica_aplicacion.News;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface NewsRepository extends JpaRepository<News, Long>{
    
}
