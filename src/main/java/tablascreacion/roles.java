package tablascreacion;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")	

public class roles {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private String nombreRol;
	
	@ManyToMany(mappedBy = "roles")
	private Set<usuarios> usuarios = new HashSet<>();
	
	public Set<usuarios> getUsuarios() {
		return usuarios;
	}
	
	public roles() {}
	
	public roles(String nombreRol) {
		this.nombreRol = nombreRol;
	}
	
	public void setUsuarios(Set<usuarios> usuarios) {
		this.usuarios = usuarios;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombreRol() {
		return nombreRol;
	}

	public void setNombreRol(String nombreRol) {
		this.nombreRol = nombreRol;
	}
}
