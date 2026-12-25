package theboys.sorrentomarina.e2e.gestioneLido;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Accesso alla dashboard del responsabile lido. */
public class TestDashboardLido extends SystemTestCase {

  /** Il responsabile lido vede la propria dashboard. */
  @Test
  public void testDashboardOk() {
    login("rootLido", "Password3");
    open("/dashboard");

    assertTrue(pageContains("Dashboard Responsabile Lido:"));
  }
}
