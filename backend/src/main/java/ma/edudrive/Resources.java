package ma.edudrive;
import jakarta.persistence.LockModeType;
import java.util.*;
import org.springframework.data.jpa.repository.*;
public interface Resources extends JpaRepository<Resource, Long> {
  // Verrou dans l'ordre des id : sérialise les réservations concurrentes sans interblocage
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select r from Resource r where r.id in :ids order by r.id")
  List<Resource> lock(Collection<Long> ids);
}
