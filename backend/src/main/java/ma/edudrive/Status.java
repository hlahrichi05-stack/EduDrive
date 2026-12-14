package ma.edudrive;
import java.util.Set;
public enum Status {
  DEMANDEE, PLANIFIEE, CONFIRMEE, EN_COURS, TERMINEE, ANNULEE, ABSENT;
  public boolean canBecome(Status next) {
    return (switch (this) {
      case DEMANDEE -> Set.of(PLANIFIEE, ANNULEE);
      case PLANIFIEE -> Set.of(CONFIRMEE, ANNULEE);
      case CONFIRMEE -> Set.of(EN_COURS, ANNULEE, ABSENT);
      case EN_COURS -> Set.of(TERMINEE);
      default -> Set.<Status>of();
    }).contains(next);
  }
}
