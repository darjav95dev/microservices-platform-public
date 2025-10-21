package formacion.alten.cursoMicroservicios.auth.repository;

import formacion.alten.cursoMicroservicios.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUsername(String username);
//    User findById(Long id);
}
