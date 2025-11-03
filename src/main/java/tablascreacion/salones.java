package tablascreacion;
import jakarta.persistence.*;
@Entity
@Table(name = "salones")

public class salones {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, unique = true)
	private Integer nombreSalon;
	
	public salones() {}
	public salones(Integer nombreSalon) {
		this.nombreSalon = nombreSalon;
	}
	
	@ManyToMany(mappedBy = "salones")
	
	
	private java.util.List<materias> materias;
	
	public java.util.List<materias> getMaterias() {
		return materias;
	}
	
	public void setMaterias(java.util.List<materias> materias) {
		this.materias = materias;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getNombreSalon() {
		return nombreSalon;
	}

	public void setNombreSalon(Integer nombreSalon) {
		this.nombreSalon = nombreSalon;
	}

}
