package theboys.sorrentomarina.managers.managersUtils;

import at.favre.lib.crypto.bcrypt.BCrypt;
import at.favre.lib.crypto.bcrypt.LongPasswordStrategies;
import at.favre.lib.crypto.bcrypt.LongPasswordStrategy;

import java.security.SecureRandom;

/**
 * Hashes and checks the passwords of the users with bcrypt.
 *
 * <p>Every hash has its own random salt, so the same password gives different hashes: a password
 * is checked with {@link #matches(String, String)}, not by comparing two hashes.
 */
public final class PasswordHasher {

  /** Each increment doubles the time needed to compute a hash. */
  private static final int COST = 10;
  private static final BCrypt.Version VERSION = BCrypt.Version.VERSION_2A;
  /** bcrypt reads 72 bytes at most: longer passwords are first reduced with SHA-512. */
  private static final LongPasswordStrategy LONG_PASSWORDS =
      LongPasswordStrategies.hashSha512(VERSION);

  private PasswordHasher() {
  }

  /**
   * @param password the password in clear text
   * @return the bcrypt hash to store, 60 characters long
   */
  public static String hash(String password) {
    return BCrypt.with(VERSION, new SecureRandom(), LONG_PASSWORDS)
        .hashToString(COST, password.toCharArray());
  }

  /**
   * @param password the password in clear text
   * @param storedHash the hash read from the database
   * @return true if the password produced the hash; false also for a missing or non-bcrypt hash
   */
  public static boolean matches(String password, String storedHash) {
    if (password == null || storedHash == null) {
      return false;
    }
    return BCrypt.verifyer(VERSION, LONG_PASSWORDS)
        .verify(password.toCharArray(), storedHash).verified;
  }
}
