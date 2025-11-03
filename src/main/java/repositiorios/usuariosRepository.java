package repositiorios;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import tablascreacion.usuarios;

public interface usuariosRepository extends JpaRepository<usuarios, Long> {
	
	Optional<usuarios> findByNombre(String nombre);

}
