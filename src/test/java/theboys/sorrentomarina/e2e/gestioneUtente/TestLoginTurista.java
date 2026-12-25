package theboys.sorrentomarina.e2e.gestioneUtente;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Login del turista. */
public class TestLoginTurista extends SystemTestCase {

  /** Credenziali corrette. */
  @Test
  public void testLoginTuristaOk() {
    login("turista", "Password2");

    assertTrue(pageContains("Benvenuto turista"));
  }

  /** Username inesistente. */
  @Test
  public void testLoginTuristaUsernameNotOk() {
    login("123", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username corretto e password sbagliata. */
  @Test
  public void testLoginTuristaPasswordNotOk() {
    login("turista", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username e password vuoti. */
  @Test
  public void testLoginTuristaEmptyFields() {
    login("", "");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }
}
