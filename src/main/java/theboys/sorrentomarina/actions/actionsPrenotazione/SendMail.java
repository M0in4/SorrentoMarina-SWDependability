package theboys.sorrentomarina.actions.actionsPrenotazione;

import java.util.function.UnaryOperator;
import org.apache.commons.mail.*;
/**
 * @author theboys
 */
public class SendMail {

  /** SMTP account, read from the environment instead of the source code. */
  static final String ENV_USER = "SMTP_USER";
  static final String ENV_PASSWORD = "SMTP_PASSWORD";
  /** Optional sender address; defaults to the SMTP account. */
  static final String ENV_FROM = "SMTP_FROM";

  private static final String SMTP_HOST = "smtp.gmail.com";
  private static final int SMTP_PORT = 465;

  private final String oggetto;
  private final String msg;
  private final String dest;
  private final UnaryOperator<String> env;


  public SendMail(String oggetto, String msg, String dest) {
    this(oggetto, msg, dest, System::getenv);
  }

  /**
   * @param env lookup of environment variables, replaceable in tests
   */
  SendMail(String oggetto, String msg, String dest, UnaryOperator<String> env) {
    this.oggetto = oggetto;
    this.msg = msg;
    this.dest = dest;
    this.env = env;
  }

  /**
   * Invia una E-mail
   *
   * @throws EmailException se le credenziali SMTP non sono configurate o l'invio fallisce
   */
  public void send() throws EmailException {
    String user = env.apply(ENV_USER);
    String password = env.apply(ENV_PASSWORD);
    if (isBlank(user) || isBlank(password)) {
      throw new EmailException("SMTP credentials not configured: set " + ENV_USER + " and " + ENV_PASSWORD);
    }

    Email email = new SimpleEmail();
    email.setHostName(SMTP_HOST);
    email.setSmtpPort(SMTP_PORT);
    email.setAuthenticator(new DefaultAuthenticator(user, password));
    email.setSSLOnConnect(true);
    // Verify that the certificate belongs to the SMTP host (CodeQL java/insecure-smtp-ssl)
    email.setSSLCheckServerIdentity(true);
    email.setFrom(senderAddress(user, env.apply(ENV_FROM)));
    email.setSubject(oggetto);
    email.setMsg(msg);
    email.addTo(dest);
    email.setStartTLSEnabled(true);
    email.send();

  }

  /**
   * @return the configured sender address, or the SMTP account when none is set
   */
  static String senderAddress(String user, String from) {
    return isBlank(from) ? user : from;
  }

  private static boolean isBlank(String value) {
    return value == null || value.isBlank();
  }
}
