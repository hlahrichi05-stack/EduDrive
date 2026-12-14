package ma.edudrive;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Lesson {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY) public Long id;
  public Long studentId, instructorId, vehicleId;
  public LocalDateTime startsAt, endsAt;
  @Enumerated(EnumType.STRING) public Status status = Status.PLANIFIEE;
  void moveTo(Status next) {
    if (!status.canBecome(next)) throw new IllegalStateException("Transition interdite : " + status + " -> " + next);
    status = next;
  }
}
