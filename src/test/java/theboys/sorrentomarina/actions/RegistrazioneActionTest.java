package theboys.sorrentomarina.actions;

import org.junit.jupiter.api.*;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsUtente.RegistrazioneAction;
import theboys.sorrentomarina.managers.managersUtente.TableTuristaManager;
import theboys.sorrentomarina.managers.managersUtente.TuristaManager;
import theboys.sorrentomarina.models.modelsUtente.Turista;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import javax.sql.DataSource;


import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
/**
 * @author theBoys
 */
public class RegistrazioneActionTest extends ActionSetupDB {

  private RegistrazioneAction rgAction;

  /**
   * Test nel caso il nome sia non corretto
   */
  @Test
  public void testExecuteFailNomeFormat(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("M1rio");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso il cognome sia non corretto
   */
  @Test
  public void testExecuteFailCognomeFormat(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("P1rova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso l'email sia non corretta
   */
  @Test
  public void testExecuteFailEmailFormat(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmailcom");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso l'username sia non corretto
   */
  @Test
  public void testExecuteFailUsernameFormat(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mim");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso la password e la confermaPassword non coincidano
   */
  @Test
  public void testExecuteFailPasswordFormat(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Mariooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Mari1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso i dati siano inseriti correttamente
   */
  @Test
  public void testExecuteSuccessValidation(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);

    TuristaManager tm = new TableTuristaManager(mockConnection);
    Turista t = null;
    try {
      t = tm.retriveById(5);
    } catch (SQLException e){}

    assertNotNull(t);
    assertEquals("redirect:/SorrentoMarina/", page);
    // The session holds the stored user: with its id and without the clear-text password
    verify(mockSession).setAttribute(eq("utente"), argThat(user -> user instanceof Turista saved
        && saved.getId() == 5 && !"Marioooo1".equals(saved.getPassword_turista())));
  }

  /**
   * Test nel caso il nome sia non corretto
   */
  @Test
  public void testExecuteNomeNull(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn(null);
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso il cognome sia non corretto
   */
  @Test
  public void testExecuteFailCognomeNull(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn(null);
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso l'email sia non corretta
   */
  @Test
  public void testExecuteFailEmailNull(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn(null);
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso l'username sia non corretto
   */
  @Test
  public void testExecuteFailUsernameNull(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn(null);
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso la password e la confermaPassword non coincidano
   */
  @Test
  public void testExecuteFailPasswordNull(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn(null);
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso il nome sia non corretto
   */
  @Test
  public void testExecuteNomeLenght(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso il cognome sia non corretto
   */
  @Test
  public void testExecuteFailCognomeLenght(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso l'username sia non corretto
   */
  @Test
  public void testExecuteFailUsernameLenght(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("");
    Mockito.when(mockReq.getParameter("password")).thenReturn("Marioooo1");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /**
   * Test nel caso la password e la confermaPassword non coincidano
   */
  @Test
  public void testExecuteFailPasswordLenght(){
    Mockito.when(mockReq.getParameter("nome")).thenReturn("Mario");
    Mockito.when(mockReq.getParameter("cognome")).thenReturn("Prova");
    Mockito.when(mockReq.getParameter("email")).thenReturn("prova@gmail.com");
    Mockito.when(mockReq.getParameter("username")).thenReturn("mimmuzzo");
    Mockito.when(mockReq.getParameter("password")).thenReturn("");
    Mockito.when(mockReq.getParameter("passwordConferma")).thenReturn("Marioooo1");

    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    rgAction = new RegistrazioneAction();
    String page = this.rgAction.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/registrazione.jsp", page);
  }

  /*
   * The tests below use their own request and session mocks instead of the
   * static ones shared by the class, so that verify() only sees the
   * interactions of the test itself.
   */

  private static final String REGISTRAZIONE = "/WEB-INF/views/registrazione.jsp";

  private HttpServletRequest validRequest(HttpSession session, DataSource db) {
    HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    when(ctx.getAttribute("db")).thenReturn(db);
    when(request.getServletContext()).thenReturn(ctx);
    when(request.getSession()).thenReturn(session);
    when(request.getParameter("nome")).thenReturn("Mario");
    when(request.getParameter("cognome")).thenReturn("Prova");
    when(request.getParameter("email")).thenReturn("prova@gmail.com");
    when(request.getParameter("username")).thenReturn("mimmuzzo");
    when(request.getParameter("password")).thenReturn("Marioooo1");
    when(request.getParameter("passwordConferma")).thenReturn("Marioooo1");
    return request;
  }

  /**
   * Ogni regola della password viene violata da un caso diverso
   */
  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"Ab1", "marioooo1", "MARIOOOO1", "Marioooooo"})
  public void invalidPasswordFormatIsRejected(String password) {
    HttpSession session = Mockito.mock(HttpSession.class);
    HttpServletRequest request = validRequest(session, mockConnection);
    when(request.getParameter("password")).thenReturn(password);
    when(request.getParameter("passwordConferma")).thenReturn(password);

    String page = new RegistrazioneAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals(REGISTRAZIONE, page);
    verify(request).setAttribute("messaggio", "Campo Password non valido");
    verify(session, never()).setAttribute(anyString(), any());
  }

  /**
   * Username assente o con caratteri non alfanumerici
   */
  @ParameterizedTest
  @NullSource
  @ValueSource(strings = {"mimmu_zz"})
  public void invalidUsernameIsRejected(String username) {
    HttpSession session = Mockito.mock(HttpSession.class);
    HttpServletRequest request = validRequest(session, mockConnection);
    when(request.getParameter("username")).thenReturn(username);

    String page = new RegistrazioneAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals(REGISTRAZIONE, page);
    verify(request).setAttribute("messaggio", "Campo Username non valido");
  }

  /**
   * Errore del database: la registrazione fallisce e nessun utente entra in sessione
   */
  @Test
  public void databaseErrorKeepsUserLoggedOut() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    HttpSession session = Mockito.mock(HttpSession.class);
    HttpServletRequest request = validRequest(session, brokenDb);

    String page = new RegistrazioneAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals(REGISTRAZIONE, page);
    verify(request).setAttribute("messaggio", "Non hai riempito correttamente i campi");
    verify(session, never()).setAttribute(anyString(), any());
  }

}