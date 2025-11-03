package tablascreacion;

import java.util.Set;

import jakarta.persistence.*;

@Entity
@Table(name = "materias")

public class materias {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "idMateria")
	private Long idMateria;
	
	@Column(nullable = false, unique = true, length = 30)
	private String nombreMateria;
	
	@Column(nullable = false, length = 100)
	private String descripcionMateria;
	
	@Column(nullable = false)
	private String Horario;
	
	public materias() {}
	
	public materias(String nombreMateria, String descripcionMateria) {
		this.nombreMateria = nombreMateria;
		this.descripcionMateria = descripcionMateria;
	}
	
	//relacion con salones
	@ManyToMany
	@JoinTable(
		name = "materias_salones",
		joinColumns = @JoinColumn(name = "materia_id"),
		inverseJoinColumns = @JoinColumn(name = "salon_id")
	)
	private Set<salones> salones = new java.util.HashSet<>();
	
	//relacion con usuarios (profesores)
	@ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	@JoinTable(
		name = "materias_usuarios",
		joinColumns = @JoinColumn(name = "materia_id"),
		inverseJoinColumns = @JoinColumn(name = "usuario_id")
	)
	private Set<usuarios> profesores = new java.util.HashSet<>();
	
	
	public Set<salones> getSalones() {
		return salones;
	}
	
	public void setSalones(Set<salones> salones) {
		this.salones = salones;
	}
	
	public Set<usuarios> getProfesores() {
		return profesores;
	}
	
	public void setProfesores(Set<usuarios> profesores) {
		this.profesores = profesores;
	}
	
	public Long getIdMateria() {
		return idMateria;
	}

	public void setIdMateria(Long idMateria) {
		this.idMateria = idMateria;
	}

	public String getNombreMateria() {
		return nombreMateria;
	}

	public void setNombreMateria(String nombreMateria) {
		this.nombreMateria = nombreMateria;
	}
	
	public String getDescripcionMateria() {
		return descripcionMateria;
	}
	
	public void setDescripcionMateria(String descripcionMateria) {
		this.descripcionMateria = descripcionMateria;
	}
	
	public String getHorario() {
		return Horario;
	}
	
	public void setHorario(String horario) {
		this.Horario = horario;
	}
}
