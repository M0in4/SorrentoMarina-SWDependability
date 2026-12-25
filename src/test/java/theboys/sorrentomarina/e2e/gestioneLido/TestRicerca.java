package theboys.sorrentomarina.e2e.gestioneLido;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Ricerca di un lido. */
public class TestRicerca extends SystemTestCase {

  /** La ricerca per nome non distingue maiuscole e minuscole. */
  @Test
  public void testRicercaSoloNome() {
    open("/");
    fill("nomeRicerca", "Al chicco d'oro");
    submit("RicercaForm");

    assertTrue(pageContains("Al Chicco d'Oro"));
  }
}
