package theboys.sorrentomarina.e2e.gestioneUtente;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Modifica della password di un turista. */
public class TestModificaCredenziali extends SystemTestCase {

  private static final String USERNAME = "andreapirlo";
  private static final String PASSWORD = "Andreapirlo1";

  /** Password attuale corretta: si torna al login. */
  @Test
  public void testModificaCredenzialiOk() {
    changePassword(PASSWORD, PASSWORD);

    assertEquals(url("/login"), driver.getCurrentUrl());
  }

  /** La nuova password sostituisce quella vecchia. */
  @Test
  public void testLoginConNuovaPassword() {
    String newPassword = "Andreapirlo3";
    changePassword(PASSWORD, newPassword);

    login(USERNAME, PASSWORD);
    assertTrue(pageContains("Credenziali non corrette! Riprova."));
    login(USERNAME, newPassword);
    assertTrue(pageContains("Benvenuto " + USERNAME));

    // Restore the password used by the other tests
    open("/profilo");
    submitPasswords(newPassword, PASSWORD);
    assertEquals(url("/login"), driver.getCurrentUrl());
  }

  /** Password attuale in un formato non valido. */
  @Test
  public void testModificaCredenzialiOldNotOk() {
    changePassword("11111", PASSWORD);

    assertTrue(pageContains("Password Attuale non valida"));
  }

  /** Nuova password in un formato non valido. */
  @Test
  public void testModificaCredenzialiNewNotOk() {
    changePassword(PASSWORD, "00000");

    assertTrue(pageContains("Nuova password non valida"));
  }

  /** Password attuale sbagliata: si resta sul profilo. */
  @Test
  public void testModificaCredenzialiOldNotEquals() {
    changePassword("Andreapirlo2", PASSWORD);

    assertEquals(url("/profilo"), driver.getCurrentUrl());
  }

  private void changePassword(String oldPassword, String newPassword) {
    login(USERNAME, PASSWORD);
    open("/profilo");
    submitPasswords(oldPassword, newPassword);
  }

  private void submitPasswords(String oldPassword, String newPassword) {
    fill("oldPassword", oldPassword);
    fill("newPassword", newPassword);
    submit("modificaCredenzialiForm");
  }
}
