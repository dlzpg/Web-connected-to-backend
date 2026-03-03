package practica.practica_aplicacion.Usuarios;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface UserRepository extends JpaRepository<Usuario, Long>{
    Usuario findByEmail(String email);
}
