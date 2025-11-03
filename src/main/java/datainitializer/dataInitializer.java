package datainitializer;

import tablascreacion.roles;
import tablascreacion.usuarios;
import tablascreacion.materias;
import tablascreacion.salones; 
import repositiorios.materiasRepository;
import repositiorios.rolesRepository;
import repositiorios.salonesRepository;
import repositiorios.usuariosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;


@Component
public class dataInitializer implements ApplicationRunner {
		
	@Autowired
		private materiasRepository materialRepository;
	@Autowired
		private rolesRepository roleRepository;
	@Autowired
		private usuariosRepository usuarioRepository;
	@Autowired
		private salonesRepository salonRepository;
	@Autowired
		private PasswordEncoder passwordEncoder;
	
	@Override
	@Transactional
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		if(roleRepository.findByNombreRol("RECTOR").isEmpty()) {
			roleRepository.save(new roles("RECTOR")); 
		}
		if(roleRepository.findByNombreRol("ESTUDIANTE").isEmpty()) {
			roleRepository.save(new roles("ESTUDIANTE")); 
		}
		if(roleRepository.findByNombreRol("PROFESOR").isEmpty()) {
			roleRepository.save(new roles("PROFESOR")); 
		}
		if(usuarioRepository.findByNombre("rector").isEmpty()) {
			usuarios rector = new usuarios("rector", passwordEncoder.encode("Rector123"));
			roles rectorRole = roleRepository.findByNombreRol("RECTOR").get();
			rector.getRoles().add(rectorRole);
			usuarioRepository.save(rector);
		}
		if(usuarioRepository.findByNombre("estudiante").isEmpty()) {
			usuarios estudiante = new usuarios("estudiante", passwordEncoder.encode("Estudiante123"));
			roles estudianteRole = roleRepository.findByNombreRol("ESTUDIANTE").get();
			estudiante.getRoles().add(estudianteRole);
			usuarioRepository.save(estudiante);
		}
		if(usuarioRepository.findByNombre("profesor").isEmpty()) {
			usuarios profesor = new usuarios("profesor", passwordEncoder.encode("Profesor123"));
			roles profesorRole = roleRepository.findByNombreRol("PROFESOR").get();
			profesor.getRoles().add(profesorRole);
			usuarioRepository.save(profesor);
		}
		if(salonRepository.count() == 0) {
			salonRepository.save(new salones(101)); 
			salonRepository.save(new salones(102));  
		}
		if(materialRepository.count() == 0) {
			materias matematica = new materias("Matematica", "Estudio de los numeros y las operaciones");
			materias historia = new materias("Historia", "Estudio de los eventos pasados y su impacto en la sociedad");
			
			// Asignar horarios
			matematica.setHorario("Lunes 08:00 - 10:00");
			historia.setHorario("Martes 10:00 - 12:00");
			
			salones salon101 = salonRepository.findByNombreSalon(101).get();
			salones salon102 = salonRepository.findByNombreSalon(102).get();
			usuarios profesor = usuarioRepository.findByNombre("profesor").get();
			
			// Asignar salones a las materias
			matematica.getSalones().add(salon101);
			historia.getSalones().add(salon102);
			
			// Asignar profesores a las materias
			matematica.getProfesores().add(profesor);
			historia.getProfesores().add(profesor);
			
			materialRepository.save(matematica);
			materialRepository.save(historia);
		}

		
	}
}
