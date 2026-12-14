package ma.edudrive;
import java.time.*;
import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class BookingService {
  private final Lessons lessons;
  private final Resources resources;
  BookingService(Lessons l, Resources r) { lessons = l; resources = r; }

  @Transactional
  public Lesson book(Long s, Long i, Long v, LocalDateTime start, int minutes) {
    if (!Set.of(30, 60, 90).contains(minutes)) throw new IllegalArgumentException("Durée : 30, 60 ou 90 min");
    if (start.isBefore(LocalDateTime.now().plusDays(2))) throw new IllegalArgumentException("Réserver au moins 2 jours à l'avance");
    var locked = resources.lock(List.of(s, i, v));
    var student = check(locked, s, "STUDENT");
    check(locked, i, "INSTRUCTOR");
    check(locked, v, "VEHICLE");
    var end = start.plusMinutes(minutes);
    if (lessons.conflicts(s, i, v, start, end)) throw new IllegalStateException("Créneau déjà occupé (élève, moniteur ou véhicule)");
    if (student.balanceMinutes < minutes) throw new IllegalStateException("Solde insuffisant");
    student.balanceMinutes -= minutes;
    var l = new Lesson();
    l.studentId = s; l.instructorId = i; l.vehicleId = v; l.startsAt = start; l.endsAt = end;
    return lessons.save(l);
  }

  @Transactional
  public Lesson cancel(Long id) {
    var l = lessons.findById(id).orElseThrow(() -> new IllegalArgumentException("Leçon introuvable"));
    var student = resources.lock(List.of(l.studentId)).get(0);
    l.moveTo(Status.ANNULEE);
    if (refundable(l.startsAt, LocalDateTime.now()))
      student.balanceMinutes += (int) Duration.between(l.startsAt, l.endsAt).toMinutes();
    return l;
  }

  static boolean refundable(LocalDateTime start, LocalDateTime now) { return !now.isAfter(start.minusHours(24)); }

  private Resource check(List<Resource> list, Long id, String type) {
    return list.stream().filter(r -> r.id.equals(id) && r.type.equals(type)).findFirst()
        .orElseThrow(() -> new IllegalArgumentException(type + " introuvable"));
  }
}
