package tareas;

import modelo.Tarea;
import repository.TareaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatos(TareaRepository repo) {
        return args -> {
            repo.save(new Tarea("Aprender MVC", "Modelo Vista Controlador con Spring Boot"));
            repo.save(new Tarea("Subir a GitHub", "Crear repo y hacer push a main"));
            Tarea completada = new Tarea("Instalar IntelliJ", "Ya lo tengo instalado");
            completada.setCompletada(true);
            repo.save(completada);
        };
    }
}