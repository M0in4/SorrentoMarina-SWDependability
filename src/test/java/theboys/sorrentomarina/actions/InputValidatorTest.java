package theboys.sorrentomarina.actions;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import theboys.sorrentomarina.actions.actionsUtils.InputValidator;

class InputValidatorTest {

  @ParameterizedTest
  @ValueSource(strings = {"abc@gmail.com", "mario.rossi@unisa.it", "a-b.c@sub.dominio.it", "a_1@x.co"})
  void acceptsValidEmails(String email) {
    assertTrue(InputValidator.isEmail(email));
  }

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", "abc", "abc@", "@gmail.com", "abc@gmail", "a..b@gmail.com", ".a@gmail.com",
      "abc@gmail.", "a b@gmail.com"})
  void rejectsInvalidEmails(String email) {
    assertFalse(InputValidator.isEmail(email));
  }

  @Test
  void emailCheckIsFastOnHostileInput() {
    String hostile = "a".repeat(5000) + "!";
    assertTimeoutPreemptively(Duration.ofSeconds(1), () -> assertFalse(InputValidator.isEmail(hostile)));
  }

  @ParameterizedTest
  @ValueSource(strings = {"password1", "1", "abc9def"})
  void detectsDigits(String value) {
    assertTrue(InputValidator.containsDigit(value));
  }

  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"", "password", "abc/:"})
  void detectsMissingDigits(String value) {
    assertFalse(InputValidator.containsDigit(value));
  }
}
