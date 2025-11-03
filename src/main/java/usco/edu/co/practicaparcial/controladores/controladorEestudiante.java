package usco.edu.co.practicaparcial.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import servicios.ServicioMaterias;
import servicios.ServicioUsuario;

@Controller
public class controladorEestudiante {
	
	@Autowired
	private ServicioMaterias servicioMaterias;
	
	@Autowired
	private ServicioUsuario servicioUsuario;
	
	@GetMapping("/estudiante/dashboard")
	public String dashboardEstudiante(Model model) {
		
		model.addAttribute("usuario", servicioUsuario.obtenerUsuarioAutenticado());
		return "estudiante/dashboard"; // Template: estudiante/dashboard.html
	}
	
	@GetMapping("/estudiante/listarMaterias")
	public String listarMateriasEstudiante(Model model) {
		model.addAttribute("usuario", servicioUsuario.obtenerUsuarioAutenticado());
		model.addAttribute("materias", servicioMaterias.obtenerTodasLasMaterias());
		return "estudiante/listarMaterias"; // Template: estudiante/listarMaterias.html
	}

}
