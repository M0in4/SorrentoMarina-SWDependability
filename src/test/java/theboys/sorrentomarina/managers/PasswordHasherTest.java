package theboys.sorrentomarina.managers;

import org.junit.jupiter.api.Test;
import theboys.sorrentomarina.managers.managersUtils.PasswordHasher;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PasswordHasherTest {

  private static final String PASSWORD = "Password1";

  @Test
  public void hashIsBcryptAndFitsTheDatabaseColumn() {
    String hash = PasswordHasher.hash(PASSWORD);

    assertTrue(hash.startsWith("$2a$10$"), hash);
    assertEquals(60, hash.length());
  }

  @Test
  public void samePasswordGivesDifferentHashes() {
    assertNotEquals(PasswordHasher.hash(PASSWORD), PasswordHasher.hash(PASSWORD));
  }

  @Test
  public void onlyTheRightPasswordMatches() {
    String hash = PasswordHasher.hash(PASSWORD);

    assertTrue(PasswordHasher.matches(PASSWORD, hash));
    assertFalse(PasswordHasher.matches("Password2", hash));
  }

  @Test
  public void passwordsLongerThan72BytesAreFullyChecked() {
    String prefix = "a1".repeat(40);
    String hash = PasswordHasher.hash(prefix + "x");

    assertTrue(PasswordHasher.matches(prefix + "x", hash));
    assertFalse(PasswordHasher.matches(prefix + "y", hash));
  }

  @Test
  public void missingValuesNeverMatch() {
    assertFalse(PasswordHasher.matches(null, PasswordHasher.hash(PASSWORD)));
    assertFalse(PasswordHasher.matches(PASSWORD, null));
  }

  /** The hash itself must not work as a password, and an old SHA-1 hash is not accepted. */
  @Test
  public void hashFromAnotherAlgorithmIsRejected() {
    String sha1OfPassword = "70ccd9007338d6d81dd3b6271621b9cf9a97ea00";

    assertFalse(PasswordHasher.matches(PASSWORD, sha1OfPassword));
    assertFalse(PasswordHasher.matches(sha1OfPassword, sha1OfPassword));
  }
}
