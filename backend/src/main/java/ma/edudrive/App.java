package ma.edudrive;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
@SpringBootApplication
public class App {
  public static void main(String[] a) { SpringApplication.run(App.class, a); }
  @Bean CommandLineRunner seed(Resources r) {
    return a -> { if (r.count() == 0) {
      r.save(new Resource("STUDENT", "Élève démo", 1200));
      r.save(new Resource("INSTRUCTOR", "Moniteur démo", 0));
      r.save(new Resource("VEHICLE", "Dacia démo", 0));
    }};
  }
}
