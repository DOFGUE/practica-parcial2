package servicios;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import repositiorios.materiasRepository;
import tablascreacion.materias;
import tablascreacion.usuarios;

@Service
public class ServicioMaterias {
	
	@Autowired
	private materiasRepository repositorioMaterias;
	
	/**
	 * Obtiene todas las materias
	 * Cualquier usuario autenticado puede ver las materias
	 */
	public List<materias> obtenerTodasLasMaterias() {
		return repositorioMaterias.findAll();
	}
	
	/**
	 * Obtiene una materia por ID
	 */
	public Optional<materias> obtenerMateriaPorId(Long id) {
		return repositorioMaterias.findById(id);
	}
	
	/**
	 * Crear nueva materia
	 */
	public materias crearMateria(materias materia) {
		return repositorioMaterias.save(materia);
	}
	
	/**
	 * Editar materia completa (nombre, descripción, salones)
	 */
	public materias editarMateria(Long id, materias materiaNueva) {
		materias materiaExistente = repositorioMaterias.findById(id)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
		
		materiaExistente.setNombreMateria(materiaNueva.getNombreMateria());
		materiaExistente.setDescripcionMateria(materiaNueva.getDescripcionMateria());
		materiaExistente.setSalones(materiaNueva.getSalones());
		
		return repositorioMaterias.save(materiaExistente);
	}
	
	/**
	 * Editar solo el salón de una materia
	 */
	public materias editarSalonMateria(Long id, tablascreacion.salones nuevoSalon) {
		materias materia = repositorioMaterias.findById(id)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
		
		// Agregar el nuevo salón
		materia.getSalones().add(nuevoSalon);
		
		return repositorioMaterias.save(materia);
	}
	
	/**
	 * Eliminar materia
	 */
	public void eliminarMateria(Long id) {
		repositorioMaterias.deleteById(id);
	}
	
	/**
	 * Obtener todas las materias asignadas a un profesor específico
	 */
	public List<materias> obtenerMateriasDelProfesor(usuarios profesor) {
		return repositorioMaterias.findAll().stream()
				.filter(materia -> materia.getProfesores().contains(profesor))
				.collect(Collectors.toList());
	}
	
	/**
	 * Editar solo el horario de una materia
	 */
	public materias editarHorarioMateria(Long id, String nuevoHorario) {
		materias materia = repositorioMaterias.findById(id)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
		
		materia.setHorario(nuevoHorario);
		
		return repositorioMaterias.save(materia);
	}
}
