package ma.edudrive;
import java.time.LocalDateTime;
import java.util.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/lessons")
public class LessonController {
  record Booking(Long studentId, Long instructorId, Long vehicleId, LocalDateTime startsAt, int minutes) {}
  private final BookingService service;
  private final Lessons lessons;
  LessonController(BookingService s, Lessons l) { service = s; lessons = l; }
  @GetMapping List<Lesson> list(@RequestParam Long studentId) { return lessons.findByStudentIdOrderByStartsAt(studentId); }
  @PostMapping Lesson book(@RequestBody Booking b) {
    return service.book(b.studentId(), b.instructorId(), b.vehicleId(), b.startsAt(), b.minutes());
  }
  @PostMapping("/{id}/cancel") Lesson cancel(@PathVariable Long id) { return service.cancel(id); }
  @ExceptionHandler({IllegalArgumentException.class, IllegalStateException.class})
  ResponseEntity<Map<String, String>> error(RuntimeException e) {
    var code = e instanceof IllegalStateException ? HttpStatus.CONFLICT : HttpStatus.BAD_REQUEST;
    return ResponseEntity.status(code).body(Map.of("message", e.getMessage()));
  }
}
