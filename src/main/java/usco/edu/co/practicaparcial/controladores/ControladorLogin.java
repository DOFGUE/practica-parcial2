package usco.edu.co.practicaparcial.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import servicios.ServicioUsuario;

@Controller
public class ControladorLogin {
	
	@Autowired
	private ServicioUsuario servicioUsuario;
	
	/**
	 * Mostrar formulario de login
	 */
	@GetMapping("/login")
	public String mostrarLogin() {
		return "login"; // Template: login.html
	}
	
	/**
	 * Dashboard principal - Redirige según el rol del usuario
	 */
	@GetMapping("/dashboard")
	public String dashboard(Model model) {
		// Obtener el rol principal usando el servicio
		String rolPrincipal = servicioUsuario.obtenerRolPrincipal();
		
		// Redirigir según el rol
		switch(rolPrincipal) {
			case "rector":
				return "redirect:/rector/dashboard";
			case "profesor":
				return "redirect:/profesor/dashboard";
			case "estudiante":
				return "redirect:/estudiante/dashboard";
			default:
				return "redirect:/estudiante/dashboard";
		}
	}
	
	/**
	 * Página de inicio (home)
	 */
	@GetMapping("/")
	public String home(Model model) {
		return "login"; // Template: login.html
	}
	
	/**
	 * Página de acceso denegado
	 */
	@GetMapping("/acceso-denegado")
	public String accesoDenegado() {
		return "error/acceso-denegado"; // Template: error/acceso-denegado.html
	}
}
