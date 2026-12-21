package theboys.sorrentomarina.actions.actionsPrenotazione;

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

  private String oggetto;
  private String msg;
  private String dest;


  public SendMail(String oggetto, String msg, String dest) {
    this.oggetto = oggetto;
    this.msg = msg;
    this.dest = dest;
  }

  /**
   * Invia una E-mail
   *
   * @throws EmailException se le credenziali SMTP non sono configurate o l'invio fallisce
   */
  public void send() throws EmailException {
    String user = System.getenv(ENV_USER);
    String password = System.getenv(ENV_PASSWORD);
    if (isBlank(user) || isBlank(password)) {
      throw new EmailException("SMTP credentials not configured: set " + ENV_USER + " and " + ENV_PASSWORD);
    }
    String from = System.getenv(ENV_FROM);

    Email email = new SimpleEmail();
    email.setHostName(SMTP_HOST);
    email.setSmtpPort(SMTP_PORT);
    email.setAuthenticator(new DefaultAuthenticator(user, password));
    email.setSSLOnConnect(true);
    email.setFrom(isBlank(from) ? user : from);
    email.setSubject(oggetto);
    email.setMsg(msg);
    email.addTo(dest);
    email.setStartTLSEnabled(true);
    email.getMailSession().getProperties().put("mail.smtp.ssl.trust", SMTP_HOST);
    email.send();

  }

  private static boolean isBlank(String value) {
    return value == null || value.isBlank();
  }
}
