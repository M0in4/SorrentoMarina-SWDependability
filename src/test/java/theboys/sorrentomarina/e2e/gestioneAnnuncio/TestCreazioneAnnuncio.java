package theboys.sorrentomarina.e2e.gestioneAnnuncio;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Creazione di un annuncio. */
public class TestCreazioneAnnuncio extends SystemTestCase {

  /** Il nuovo annuncio compare tra quelli del lido. */
  @Test
  public void testCreazioneAnnuncio() {
    login("rootLido", "Password3");
    open("/dashboard");
    String titolo = "Apertura " + System.currentTimeMillis();
    fill("titolo", titolo);
    fill("contenuto", "Sta per aprire la nuova stagione estiva!");
    fill("foto", "/images/logoLido1.jpg");
    submit("CreazioneAnnuncioForm");
    assertTrue(pageContains("Dashboard Responsabile Lido"));

    open("/annunciRespLido");
    assertTrue(pageContains(titolo));
  }
}
