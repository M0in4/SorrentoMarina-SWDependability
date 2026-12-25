package theboys.sorrentomarina.e2e.gestioneUtente;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;

/** Registrazione di un turista. */
public class TestRegistrazioneTurista extends SystemTestCase {

  /** Dati corretti: il turista entra subito. Lo username cambia a ogni esecuzione. */
  @Test
  public void testRegistrazioneOk() {
    String username = "matteo" + System.currentTimeMillis();
    register("Matteo", "matteo@example.com", username, "Matteomattei1", "Matteomattei1");

    assertTrue(pageContains("Benvenuto " + username));
  }

  /** Username troppo corto. */
  @Test
  public void testRegistrazioneUsernameNotOk() {
    register("Matteo", "matteo@example.com", "matt", "Matteomattei1", "Matteomattei1");

    assertTrue(pageContains("Campo Username non valido"));
  }

  /** Password troppo corta. */
  @Test
  public void testRegistrazionePasswrdNotOk() {
    register("Matteo", "matteo@example.com", "matteomattei", "matt", "matt");

    assertTrue(pageContains("Campo Password non valido"));
  }

  /** Password e conferma diverse. */
  @Test
  public void testRegistrazionePasswrdNotEquals() {
    register("Matteo", "matteo@example.com", "matteomattei", "Matteomattei1", "Matteomattei2");

    assertTrue(pageContains("Password e Conferma non coincidono"));
  }

  /** Nome con numeri. */
  @Test
  public void testRegistrazioneNameNotOk() {
    register("00000", "matteo@example.com", "matteomattei", "Matteomattei1", "Matteomattei1");

    assertTrue(pageContains("Campo Nome non valido"));
  }

  /** Email non valida. */
  @Test
  public void testRegistrazioneMailNotOk() {
    register("Matteo", "12345", "matteomattei", "Matteomattei1", "Matteomattei1");

    assertTrue(pageContains("Campo Email non valido"));
  }

  private void register(String nome, String email, String username, String password,
      String conferma) {
    open("/registrazione");
    fill("nome", nome);
    fill("cognome", "Mattei");
    fill("email", email);
    fill("username", username);
    fill("password", password);
    fill("passwordConferma", conferma);
    submit("registrazioneForm");
  }
}
