package ma.edudrive;
import jakarta.persistence.*;
@Entity
public class Resource {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) Long id;
  String type, name;
  int balanceMinutes;
  protected Resource() {}
  Resource(String type, String name, int balance) { this.type = type; this.name = name; balanceMinutes = balance; }
}
