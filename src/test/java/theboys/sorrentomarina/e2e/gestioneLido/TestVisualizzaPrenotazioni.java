package theboys.sorrentomarina.e2e.gestioneLido;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Prenotazioni nella dashboard del responsabile lido. */
public class TestVisualizzaPrenotazioni extends SystemTestCase {

  /** La dashboard mostra le prenotazioni. */
  @Test
  public void testVisualizzaPrenotazioni() {
    login("rootLido", "Password3");
    open("/dashboard");

    assertTrue(pageContains("Lista prenotazioni della piattaforma"));
  }
}
