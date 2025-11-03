package repositiorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import tablascreacion.roles;

public interface rolesRepository extends JpaRepository<roles, Long> {
	Optional<roles> findByNombreRol(String nombreRol);

}
