package theboys.sorrentomarina.e2e.gestioneLido;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Incassi nella dashboard del responsabile lido. */
public class TestVisualizzaIncassi extends SystemTestCase {

  /** La dashboard mostra i guadagni. */
  @Test
  public void testVisualizzaIncassi() {
    login("rootLido", "Password3");
    open("/dashboard");

    assertTrue(pageContains("Guadagni (Mensili)"));
  }
}
