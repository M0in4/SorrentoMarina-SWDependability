package theboys.sorrentomarina.e2e.gestioneLido;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Modifica dei dati di un lido. */
public class TestModificaLido extends SystemTestCase {

  /** Modifica corretta: si torna alla dashboard. */
  @Test
  public void testModificaOk() {
    editLido("indirizzoLido", "Via Logoreti");

    assertEquals(url("/dashboard"), driver.getCurrentUrl());
  }

  /** Nome vuoto. */
  @Test
  public void testModificaNomeNotOk() {
    editLido("nomeLido", "   ");

    assertTrue(pageContains("Nome del Lido non valido"));
  }

  /** Indirizzo vuoto. */
  @Test
  public void testModificaIndirizzoNotOk() {
    editLido("indirizzoLido", "   ");

    assertTrue(pageContains("Indirizzo del Lido non valido"));
  }

  /** Telefono troppo corto. */
  @Test
  public void testModificaTelNotOk() {
    editLido("telefonoLido", "123");

    assertTrue(pageContains("Telefono del Lido non valido"));
  }

  /** Percorso del logo troppo corto. */
  @Test
  public void testModificaPathNotOk() {
    editLido("logoLido", "123");

    assertTrue(pageContains("Path logo del Lido non valido"));
  }

  private void editLido(String fieldName, String value) {
    login("alfio", "Forzajuve1");
    open("/mostraModificaLido");
    fill(fieldName, value);
    submit("modificaLido");
  }
}
