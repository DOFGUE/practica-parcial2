package tablascreacion;

import java.util.HashSet;
import java.util.Set;
import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class usuarios {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private String nombre;
	
	@Column(nullable = false)
	private String contrasena;
	
	private boolean enabled = true;
	
	public usuarios() {}
	public usuarios(String nombre, String contrasena) {
		this.nombre = nombre;
		this.contrasena = contrasena;
	}
	
	
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(
		name = "usuarios_roles",
		joinColumns = @JoinColumn(name = "usuario_id"),
		inverseJoinColumns = @JoinColumn(name = "rol_id")
	)
	 private Set<roles> roles = new HashSet<>();
	
	
	public Set<roles> getRoles() {
		return roles;
	}
	
	public void setRoles(Set<roles> roles) {
		this.roles = roles;
	}
	
	public void addRole(roles roles) {
		this.roles.add(roles);
	}
	
	public boolean isEnabled() {
		return enabled;
	}
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}	
	public String getContrasena() {
		return contrasena;
	}
	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}
	
	
}
