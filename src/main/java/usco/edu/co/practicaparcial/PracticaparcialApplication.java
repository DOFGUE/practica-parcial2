package usco.edu.co.practicaparcial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@ComponentScan(basePackages = {"usco.edu.co.practicaparcial", "tablascreacion", "repositiorios", "datainitializer", "servicios"})
@EnableJpaRepositories(basePackages = "repositiorios")
@EntityScan(basePackages = "tablascreacion")
public class PracticaparcialApplication {

	public static void main(String[] args) {
		SpringApplication.run(PracticaparcialApplication.class, args);
	}

}
