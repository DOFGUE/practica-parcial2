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
import servicios.ServicioSalones;
import tablascreacion.materias;


@Controller
public class ControladorRector {
	
	@Autowired
	private ServicioUsuario servicioUsuario;
	
	@Autowired
	private ServicioMaterias servicioMaterias;
	
	@Autowired
	private ServicioSalones servicioSalones;
	
	@GetMapping("/rector/dashboard")
	public String dashboardRector(Model model) {
		model.addAttribute("usuario", servicioUsuario.obtenerUsuarioAutenticado());
		return "rector/dashboard"; // Template: rector/dashboard.html
	}
	
	/**
	 * Listar todas las materias
	 */
	@GetMapping("/rector/listarMaterias")
	public String listarMaterias(Model model) {
		model.addAttribute("usuario", servicioUsuario.obtenerUsuarioAutenticado());
		model.addAttribute("materias", servicioMaterias.obtenerTodasLasMaterias());
		return "rector/listarMaterias"; // Template: rector/listarMaterias.html
	}
	
	/**
	 * Mostrar formulario para crear nueva materia
	 */
	@GetMapping("/rector/crearMateria")
	public String mostrarFormularioCrearMateria(Model model) {
		model.addAttribute("materia", new materias());
		// Solo mostrar profesores en el dropdown
		model.addAttribute("profesores", servicioUsuario.obtenerTodosProfesores());
		// Mostrar salones disponibles
		model.addAttribute("salones", servicioSalones.obtenerTodosSalones());
		return "rector/crearMateria"; // Template: rector/crearMateria.html
	}
	
	/**
	 * Guardar nueva materia
	 */
	@PostMapping("/rector/guardarMateria")
	public String guardarMateria(@ModelAttribute materias materia, Model model) {
		try {
			servicioMaterias.crearMateria(materia);
			return "redirect:/rector/listarMaterias";
		} catch (Exception e) {
			model.addAttribute("error", "Error al guardar la materia: " + e.getMessage());
			model.addAttribute("materia", materia);
			model.addAttribute("profesores", servicioUsuario.obtenerTodosProfesores());
			model.addAttribute("salones", servicioSalones.obtenerTodosSalones());
			return "rector/crearMateria";
		}
	}
	
	/**
	 * Mostrar formulario para editar materia
	 */
	@GetMapping("/rector/editarMateria/{id}")
	public String mostrarFormularioEditarMateria(@PathVariable Long id, Model model) {
		materias materia = servicioMaterias.obtenerMateriaPorId(id)
				.orElseThrow(() -> new RuntimeException("Materia no encontrada"));
		
		model.addAttribute("materia", materia);
		// Solo mostrar profesores en el dropdown
		model.addAttribute("profesores", servicioUsuario.obtenerTodosProfesores());
		// Mostrar salones disponibles
		model.addAttribute("salones", servicioSalones.obtenerTodosSalones());
		return "rector/editarMateria"; // Template: rector/editarMateria.html
	}
	
	/**
	 * Actualizar materia
	 */
	@PostMapping("/rector/actualizarMateria/{id}")
	public String actualizarMateria(@PathVariable Long id, @ModelAttribute materias materia, Model model) {
		try {
			servicioMaterias.editarMateria(id, materia);
			return "redirect:/rector/listarMaterias";
		} catch (Exception e) {
			model.addAttribute("error", "Error al actualizar la materia: " + e.getMessage());
			model.addAttribute("materia", materia);
			model.addAttribute("profesores", servicioUsuario.obtenerTodosProfesores());
			model.addAttribute("salones", servicioSalones.obtenerTodosSalones());
			return "rector/editarMateria";
		}
	}
	
	/**
	 * Eliminar materia
	 */
	@GetMapping("/rector/eliminarMateria/{id}")
	public String eliminarMateria(@PathVariable Long id) {
		servicioMaterias.eliminarMateria(id);
		return "redirect:/rector/listarMaterias";
	}

}
