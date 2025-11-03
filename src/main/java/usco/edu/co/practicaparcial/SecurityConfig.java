package usco.edu.co.practicaparcial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import servicios.ServicioUsuario;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	private ServicioUsuario servicioUsuario;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		auth.userDetailsService(servicioUsuario).passwordEncoder(passwordEncoder);
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http
			// ========== HEADERS PARA EVITAR CACHÉ (MÁS AGRESIVO) ==========
			.headers(headers -> headers
				.frameOptions(frame -> frame.sameOrigin())
				.cacheControl(cache -> cache.disable())
				.xssProtection()
			)
			
			.authorizeHttpRequests(authz -> authz
				// ========== RUTAS PÚBLICAS ==========
				.requestMatchers("/", "/login", "/css/**", "/js/**", "/images/**").permitAll()
				
				// ========== RUTAS DEL ESTUDIANTE ==========
				// El estudiante solo puede VER (GET)
				.requestMatchers(HttpMethod.GET, "/estudiante/**").hasRole("ESTUDIANTE")
				// El estudiante NO puede hacer POST, PUT, DELETE
				.requestMatchers(HttpMethod.POST, "/estudiante/**").denyAll()
				.requestMatchers(HttpMethod.PUT, "/estudiante/**").denyAll()
				.requestMatchers(HttpMethod.DELETE, "/estudiante/**").denyAll()
				
				// ========== RUTAS DEL PROFESOR ==========
				// El profesor puede VER (GET) y EDITAR (POST) solo el salón
				.requestMatchers(HttpMethod.GET, "/profesor/**").hasRole("PROFESOR")
				.requestMatchers(HttpMethod.POST, "/profesor/**").hasRole("PROFESOR")
				// El profesor NO puede ELIMINAR
				.requestMatchers(HttpMethod.DELETE, "/profesor/**").denyAll()
				
				// ========== RUTAS DEL RECTOR ==========
				// El rector tiene acceso completo (GET, POST, PUT, DELETE)
				.requestMatchers("/rector/**").hasRole("RECTOR")
				
				// El resto de rutas requieren autenticación
				.anyRequest().authenticated()
			)
			
			// ========== CONFIGURACIÓN DE LOGIN ==========
			.formLogin(form -> form
				.loginPage("/login")
				.permitAll()
				.defaultSuccessUrl("/dashboard", true)
			)
			
			// ========== CONFIGURACIÓN DE LOGOUT ==========
			.logout(logout -> logout
				.logoutUrl("/logout")
				.logoutSuccessUrl("/login")
				.invalidateHttpSession(true)  // Invalida la sesión
				.clearAuthentication(true)    // Limpia la autenticación
				.permitAll()
			)
			

			
			// ========== CONFIGURACIÓN CSRF ==========
			.csrf(csrf -> csrf.disable()); // Solo si lo necesitas, considera dejarlo habilitado en producción
		
		return http.build();
	}

}
