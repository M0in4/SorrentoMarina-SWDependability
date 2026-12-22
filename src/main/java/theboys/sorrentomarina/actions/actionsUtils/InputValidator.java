package theboys.sorrentomarina.actions.actionsUtils;

import java.util.regex.Pattern;

/**
 * Input checks shared by the actions.
 *
 * <p>The e-mail pattern accepts the same addresses as the previous one,
 * {@code ^\w+([\.-]?\w+)*@\w+([\.-]?\w+)*(\.\w+)+$}, but every repetition starts with a
 * separator, so matching takes linear time (CodeQL java/redos, java/polynomial-redos).
 */
public final class InputValidator {

  private static final Pattern EMAIL = Pattern.compile("^\\w+([.-]\\w+)*@\\w+([.-]\\w+)*\\.\\w+$");

  private InputValidator() {
  }

  /**
   * @param value the text to check
   * @return true if the value is a well-formed e-mail address
   */
  public static boolean isEmail(String value) {
    return value != null && EMAIL.matcher(value).matches();
  }

  /**
   * Replaces {@code value.matches(".*[0-9].*")}, which backtracks polynomially.
   *
   * @param value the text to check
   * @return true if the value contains at least one ASCII digit
   */
  public static boolean containsDigit(String value) {
    return value != null && value.chars().anyMatch(c -> c >= '0' && c <= '9');
  }
}
