package servicios;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import repositiorios.usuariosRepository;
import tablascreacion.usuarios;

@Service
public class ServicioUsuario implements UserDetailsService {
	
	@Autowired
	private usuariosRepository repositorioUsuario;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		usuarios user = repositorioUsuario.findByNombre(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
		
		// Forzar la carga de roles dentro de la transacción
		List<GrantedAuthority> authorities = user.getRoles().stream()
				.map(r -> new SimpleGrantedAuthority("ROLE_" + r.getNombreRol().toUpperCase()))
				.collect(Collectors.toList());
		
		// Si no hay roles, asignar un rol por defecto
		if (authorities.isEmpty()) {
			authorities.add(new SimpleGrantedAuthority("ROLE_ESTUDIANTE"));
		}
		
		return new org.springframework.security.core.userdetails.User(
			user.getNombre(), 
			user.getContrasena(), 
			user.isEnabled(), 
			true,  // accountNonExpired
			true,  // credentialsNonExpired
			true,  // accountNonLocked
			authorities
		);
	}
	
	/**
	 * Obtiene el usuario actualmente autenticado
	 */
	public usuarios obtenerUsuarioAutenticado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String username = auth.getName();
		
		return repositorioUsuario.findByNombre(username)
				.orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
	}
	
	/**
	 * Obtiene el rol principal del usuario autenticado
	 */
	public String obtenerRolPrincipal() {
		usuarios usuario = obtenerUsuarioAutenticado();
		
		return usuario.getRoles().stream()
				.findFirst()
				.map(rol -> rol.getNombreRol().toLowerCase())
				.orElse("estudiante");
	}
	
	/**
	 * Verifica si el usuario está autenticado
	 */
	public boolean estaAutenticado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return auth != null && auth.isAuthenticated() && !auth.getName().equals("anonymousUser");
	}
	
	/**
	 * Obtiene el nombre de usuario autenticado
	 */
	public String obtenerNombreUsuarioAutenticado() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		return auth.getName();
	}
	
	/**
	 * Obtiene un usuario por nombre
	 */
	public Optional<usuarios> obtenerUsuarioPorNombre(String nombre) {
		return repositorioUsuario.findByNombre(nombre);
	}
	
	/**
	 * Obtiene todos los usuarios que tienen el rol de PROFESOR
	 */
	public List<usuarios> obtenerTodosProfesores() {
		return repositorioUsuario.findAll().stream()
				.filter(usuario -> usuario.getRoles().stream()
						.anyMatch(rol -> rol.getNombreRol().equalsIgnoreCase("ROLE_PROFESOR") 
									  || rol.getNombreRol().equalsIgnoreCase("Profesor")))
				.collect(java.util.stream.Collectors.toList());
	}

}
