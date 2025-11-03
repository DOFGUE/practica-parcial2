package repositiorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import tablascreacion.salones;

public interface salonesRepository extends JpaRepository<salones, Long> {
	Optional<salones> findByNombreSalon(int nombreSalon);

}
