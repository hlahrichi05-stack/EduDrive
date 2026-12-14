package ma.edudrive;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.*;
public interface Lessons extends JpaRepository<Lesson, Long> {
  List<Lesson> findByStudentIdOrderByStartsAt(Long studentId);
  @Query("""
    select count(l) > 0 from Lesson l where l.status <> ma.edudrive.Status.ANNULEE
    and l.startsAt < :end and l.endsAt > :start
    and (l.studentId = :s or l.instructorId = :i or l.vehicleId = :v)""")
  boolean conflicts(Long s, Long i, Long v, LocalDateTime start, LocalDateTime end);
}
