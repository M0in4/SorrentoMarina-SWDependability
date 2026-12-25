package theboys.sorrentomarina.e2e.gestioneUtente;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Login del responsabile lido. */
public class TestLoginLido extends SystemTestCase {

  /** Credenziali corrette. */
  @Test
  public void testLoginLidoOk() {
    login("rootLido", "Password3");

    open("/dashboard");
    assertTrue(pageContains("Dashboard Responsabile Lido:"));
  }

  /** Username inesistente. */
  @Test
  public void testLoginLidoUsernameNotOk() {
    login("123", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username corretto e password sbagliata. */
  @Test
  public void testLoginLidoPasswordNotOk() {
    login("rootLido", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username e password vuoti. */
  @Test
  public void testLoginLidoEmptyFields() {
    login("", "");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }
}
