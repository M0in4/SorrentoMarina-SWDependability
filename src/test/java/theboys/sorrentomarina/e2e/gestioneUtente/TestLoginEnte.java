package theboys.sorrentomarina.e2e.gestioneUtente;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Login del responsabile ente. */
public class TestLoginEnte extends SystemTestCase {

  /** Credenziali corrette. */
  @Test
  public void testLoginEnteOk() {
    login("root", "Password1");

    open("/dashboardEnte");
    assertTrue(pageContains("Dashboard del Responsabile Ente"));
  }

  /** Username inesistente. */
  @Test
  public void testLoginEnteUsernameNotOk() {
    login("123", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username corretto e password sbagliata. */
  @Test
  public void testLoginEntePasswordNotOk() {
    login("root", "456");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }

  /** Username e password vuoti. */
  @Test
  public void testLoginEnteEmptyFields() {
    login("", "");

    assertTrue(pageContains("Credenziali non corrette! Riprova."));
  }
}
