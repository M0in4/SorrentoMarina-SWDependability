package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.apache.commons.codec.digest.DigestUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsUtente.ModificaCredenzialiAction;
import theboys.sorrentomarina.managers.managersUtente.TableResponsabileEnteManager;
import theboys.sorrentomarina.managers.managersUtente.TableResponsabileLidoManager;
import theboys.sorrentomarina.managers.managersUtente.TableTuristaManager;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileEnte;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileLido;
import theboys.sorrentomarina.models.modelsUtente.Turista;

import javax.sql.DataSource;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Checks the effects of ModificaCredenzialiAction for the three kinds of user:
 * the message shown, the session attribute removed and the new password
 * stored in the database. Seed user N has username "UsernameN" and password
 * "passwordN".
 */
public class ModificaCredenzialiActionEffectsTest extends ActionSetupDB {

  private static final String PROFILE_PAGE = "/WEB-INF/views/profilo.jsp";
  private static final String LOGIN_PAGE = "/WEB-INF/views/login.jsp";
  private static final String LOGIN_REDIRECT = "redirect:/SorrentoMarina/login";
  private static final String PROFILE_REDIRECT = "redirect:/SorrentoMarina/profilo";
  private static final String NEW_LOGIN = "Accedi con le nuove credenziali";
  private static final String WRONG_PASSWORD = "La password attuale non coincide, ricontrolla";
  private static final String NEW_PASSWORD = "nuovapass2";

  private HttpServletRequest request;
  private HttpSession session;

  @BeforeEach
  public void createMocks() {
    request = Mockito.mock(HttpServletRequest.class);
    session = Mockito.mock(HttpSession.class);
    when(request.getSession()).thenReturn(session);
    useDatabase(mockConnection);
  }

  private void useDatabase(DataSource dataSource) {
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(dataSource);
    when(request.getServletContext()).thenReturn(context);
  }

  private String submit(String oldPassword, String newPassword) {
    when(request.getParameter("oldPassword")).thenReturn(oldPassword);
    when(request.getParameter("newPassword")).thenReturn(newPassword);
    return new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));
  }

  private static DataSource brokenDatabase() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    return brokenDb;
  }

  @ParameterizedTest(name = "old ''{0}'', new ''{1}''")
  @CsvSource({
      "passwo1,    nuovapass2, Password Attuale non valida",
      "password1,  nuovapa,    Nuova password non valida",
      "password1,  nuovapass,  Nuova password non valida"
  })
  public void invalidPasswordShowsItsMessage(String oldPassword, String newPassword, String message) {
    String page = submit(oldPassword, newPassword);

    assertEquals(PROFILE_PAGE, page);
    verify(request).setAttribute("messaggio", message);
  }

  /** Without a user in session, valid passwords lead to the login page. */
  @Test
  public void passwordsOfEightCharactersAreAccepted() {
    assertEquals(LOGIN_PAGE, submit("passwo1x", "nuovapa2"));
  }

  @Test
  public void touristChangesPassword() throws SQLException {
    when(session.getAttribute("utente"))
        .thenReturn(new Turista(2, "Nome2", "Cognome2", "Email2", "Username2", "x"));

    String page = submit("password2", NEW_PASSWORD);

    assertEquals(LOGIN_REDIRECT, page);
    verify(session).removeAttribute("utente");
    verify(request).setAttribute("messaggio", NEW_LOGIN);
    assertTrue(new TableTuristaManager(mockConnection)
        .findTurista("Username2", DigestUtils.sha1Hex(NEW_PASSWORD)).isPresent());
  }

  @Test
  public void touristWithWrongPasswordGoesBackToProfile() {
    when(session.getAttribute("utente"))
        .thenReturn(new Turista(3, "Nome3", "Cognome3", "Email3", "Username3", "x"));

    String page = submit("password9", NEW_PASSWORD);

    assertEquals(PROFILE_REDIRECT, page);
    verify(request).setAttribute("messaggio", WRONG_PASSWORD);
  }

  @Test
  public void lidoManagerChangesPassword() throws SQLException {
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(2, "Nome2", "Cognome2", "Email2", "Username2", "x", 2, 1));

    String page = submit("password2", NEW_PASSWORD);

    assertEquals(LOGIN_REDIRECT, page);
    verify(session).removeAttribute("adminLido");
    verify(request).setAttribute("messaggio", NEW_LOGIN);
    assertTrue(new TableResponsabileLidoManager(mockConnection)
        .findResponsabileLido("Username2", DigestUtils.sha1Hex(NEW_PASSWORD)).isPresent());
  }

  @Test
  public void enteManagerChangesPassword() throws SQLException {
    when(session.getAttribute("adminEnte"))
        .thenReturn(new ResponsabileEnte(2, "Nome2", "Cognome2", "Email2", "Username2", "x"));

    String page = submit("password2", NEW_PASSWORD);

    assertEquals(LOGIN_REDIRECT, page);
    verify(session).removeAttribute("adminEnte");
    verify(request).setAttribute("messaggio", NEW_LOGIN);
    assertTrue(new TableResponsabileEnteManager(mockConnection)
        .findResponsabileEnte("Username2", DigestUtils.sha1Hex(NEW_PASSWORD)).isPresent());
  }

  @Test
  public void databaseErrorForLidoManagerFallsBackToLogin() throws SQLException {
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(2, "Nome2", "Cognome2", "Email2", "Username2", "x", 2, 1));
    useDatabase(brokenDatabase());

    assertEquals(LOGIN_PAGE, submit("password2", NEW_PASSWORD));
  }

  @Test
  public void databaseErrorForEnteManagerFallsBackToLogin() throws SQLException {
    when(session.getAttribute("adminEnte"))
        .thenReturn(new ResponsabileEnte(2, "Nome2", "Cognome2", "Email2", "Username2", "x"));
    useDatabase(brokenDatabase());

    assertEquals(LOGIN_PAGE, submit("password2", NEW_PASSWORD));
  }
}
