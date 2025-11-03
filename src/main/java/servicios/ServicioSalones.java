package servicios;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import repositiorios.salonesRepository;
import tablascreacion.salones;

@Service
public class ServicioSalones {
	
	@Autowired
	private salonesRepository repositorioSalones;
	
	/**
	 * Obtiene todos los salones
	 */
	public List<salones> obtenerTodosSalones() {
		return repositorioSalones.findAll();
	}
	
	/**
	 * Obtiene un salón por ID
	 */
	public Optional<salones> obtenerSalonPorId(Long id) {
		return repositorioSalones.findById(id);
	}
	
	/**
	 * Crear nuevo salón
	 */
	public salones crearSalon(salones salon) {
		return repositorioSalones.save(salon);
	}
	
	/**
	 * Editar salón
	 */
	public salones editarSalon(Long id, salones salonNuevo) {
		salones salonExistente = repositorioSalones.findById(id)
				.orElseThrow(() -> new RuntimeException("Salón no encontrado"));
		
		salonExistente.setNombreSalon(salonNuevo.getNombreSalon());
		
		return repositorioSalones.save(salonExistente);
	}
	
	/**
	 * Eliminar salón
	 */
	public void eliminarSalon(Long id) {
		repositorioSalones.deleteById(id);
	}
}
