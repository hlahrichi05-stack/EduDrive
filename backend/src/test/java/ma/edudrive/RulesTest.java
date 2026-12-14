package ma.edudrive;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
class RulesTest {
  @Test void transitions() {
    assertTrue(Status.CONFIRMEE.canBecome(Status.EN_COURS));
    assertFalse(Status.TERMINEE.canBecome(Status.ANNULEE));
  }
  @Test void annulation() {
    var now = LocalDateTime.of(2027, 1, 1, 10, 0);
    assertTrue(BookingService.refundable(now.plusHours(24), now));
    assertFalse(BookingService.refundable(now.plusHours(23), now));
  }
}
