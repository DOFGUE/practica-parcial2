package usco.edu.co.practicaparcial.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.ui.Model;

import servicios.ServicioMaterias;
import servicios.ServicioUsuario;
import tablascreacion.materias;
import tablascreacion.usuarios;

@Controller
public class controladorProfesor {
	
	@Autowired
	private ServicioUsuario servicioUsuario;
	
	@Autowired
	private ServicioMaterias servicioMaterias;
	
	/**
	 * Dashboard del profesor
	 */
	@GetMapping("/profesor/dashboard")
	public String dashboardProfesor(Model model) {
		usuarios profesorActual = servicioUsuario.obtenerUsuarioAutenticado();
		model.addAttribute("usuario", profesorActual);
		return "profesor/dashboard"; // Template: profesor/dashboard.html
	}
	
	/**
	 * Listar todas las materias asignadas al profesor autenticado
	 */
	@GetMapping("/profesor/listarMaterias")
	public String listarMateriasProfesor(Model model) {
		usuarios profesorActual = servicioUsuario.obtenerUsuarioAutenticado();
		// Obtener solo las materias donde el profesor está asignado
		model.addAttribute("materias", servicioMaterias.obtenerMateriasDelProfesor(profesorActual));
		model.addAttribute("usuario", profesorActual);
		return "profesor/listarMaterias"; // Template: profesor/listarMaterias.html
	}
	
	/**
	 * Mostrar formulario para editar horario de una materia
	 */
	@GetMapping("/profesor/editarHorario/{id}")
	public String mostrarFormularioEditarHorario(@PathVariable Long id, Model model) {
		usuarios profesorActual = servicioUsuario.obtenerUsuarioAutenticado();
		materias materia = servicioMaterias.obtenerMateriaPorId(id)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
		
		// Verificar que el profesor esté asignado a esta materia
		if (!materia.getProfesores().contains(profesorActual)) {
			throw new RuntimeException("No tienes permiso para editar esta materia");
		}
		
		model.addAttribute("materia", materia);
		model.addAttribute("profesor", profesorActual);
		return "profesor/editarHorario"; // Template: profesor/editarHorario.html
	}
	
	/**
	 * Actualizar solo el horario de una materia
	 */
	@PostMapping("/profesor/actualizarHorario/{id}")
	public String actualizarHorario(@PathVariable Long id, @ModelAttribute materias materia, Model model) {
		try {
			usuarios profesorActual = servicioUsuario.obtenerUsuarioAutenticado();
			materias materiaExistente = servicioMaterias.obtenerMateriaPorId(id)
					.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
			
			// Verificar que el profesor esté asignado a esta materia
			if (!materiaExistente.getProfesores().contains(profesorActual)) {
				throw new RuntimeException("No tienes permiso para editar esta materia");
			}
			
			// Solo actualizar el horario
			servicioMaterias.editarHorarioMateria(id, materia.getHorario());
			return "redirect:/profesor/listarMaterias";
		} catch (Exception e) {
			model.addAttribute("error", "Error al actualizar el horario: " + e.getMessage());
			model.addAttribute("materia", servicioMaterias.obtenerMateriaPorId(id).get());
			return "profesor/editarHorario";
		}
	}

}
