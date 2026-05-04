package tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication(scanBasePackages = {"tareas", "modelo", "repository", "controlador"})
@EnableJpaRepositories(basePackages = "repository")
@EntityScan(basePackages = "modelo")
public class TareasApplication {
    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
        System.out.println("Backend corriendo en http://localhost:8080");
    }
}