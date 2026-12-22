package theboys.sorrentomarina.actions.actionsPrenotazione;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Map;
import org.apache.commons.mail.EmailException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Checks that SendMail refuses to send without SMTP credentials, without touching the network.
 */
class SendMailTest {

  private static SendMail mailWith(Map<String, String> variables) {
    return new SendMail("oggetto", "messaggio", "dest@example.com", variables::get);
  }

  @Test
  void sendFailsWithoutCredentials() {
    EmailException e = assertThrows(EmailException.class, () -> mailWith(Map.of()).send());
    assertEquals("SMTP credentials not configured: set SMTP_USER and SMTP_PASSWORD", e.getMessage());
  }

  @ParameterizedTest
  @CsvSource({"' ', secret", "user@example.com, ' '"})
  void sendFailsWithBlankCredentials(String user, String password) {
    SendMail mail = mailWith(Map.of(SendMail.ENV_USER, user, SendMail.ENV_PASSWORD, password));
    assertThrows(EmailException.class, mail::send);
  }

  @Test
  void sendFailsWithoutPassword() {
    SendMail mail = mailWith(Map.of(SendMail.ENV_USER, "user@example.com"));
    assertThrows(EmailException.class, mail::send);
  }

  @Test
  void senderDefaultsToSmtpAccount() {
    assertEquals("user@example.com", SendMail.senderAddress("user@example.com", null));
    assertEquals("user@example.com", SendMail.senderAddress("user@example.com", " "));
  }

  @Test
  void senderUsesConfiguredAddress() {
    assertEquals("noreply@example.com", SendMail.senderAddress("user@example.com", "noreply@example.com"));
  }
}
