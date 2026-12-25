package theboys.sorrentomarina.actions;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import theboys.sorrentomarina.managers.managersUtils.PasswordHasher;
import theboys.sorrentomarina.actions.actionsUtente.ModificaCredenzialiAction;
import theboys.sorrentomarina.managers.managersUtente.TableTuristaManager;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileEnte;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileLido;
import theboys.sorrentomarina.models.modelsUtente.Turista;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.SQLException;
import javax.sql.DataSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
/**
 * @author theBoys
 */
public class ModificaCredenzialiActionTest extends ActionSetupDB {

  private ModificaCredenzialiAction mca;

  /**
   * Testa la classe in caso di credenziali errate
   */
  @Test
  public void testTuristaModificaCredenzialiFailure(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("Password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password2");
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    mca = new ModificaCredenzialiAction();
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista());
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("redirect:/SorrentoMarina/profilo", page);
  }

  /**
   * Testa la classe in caso di credenziali corrette
   */
  @Test
  public void testTuristaModificaCredenzialiSuccess(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("password21");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("redirect:/SorrentoMarina/login", page);
  }

  /**
   * Testa la classe in caso di credenziali giuste per il responsabile lido
   */
  @Test
  public void testRespLidoModificaCredenzialiSuccess(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("password22");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);

    mca = new ModificaCredenzialiAction();

    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(null);
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido(1, "Nome1", "Cognome1", "Email1","Username1","password1",1,1));
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("redirect:/SorrentoMarina/login", page);
  }

  /**
   * Testa la classe in caso di credenziali errate per il responsabile lido
   */
  @Test
  public void testRespLidoModificaCredenzialiFailure(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("pass1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("pass2");
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    mca = new ModificaCredenzialiAction();
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista());
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido(1, "Nome1", "Cognome1", "Email1","Username1","password1",1,1));
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali giuste per il responsabile ente
   */
  @Test
  public void testRespEnteModificaCredenzialiSuccess(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("password22");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);

    mca = new ModificaCredenzialiAction();

    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(null);
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(null);
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte(1, "Nome1", "Cognome1", "Email1","Username1","password1"));

    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("redirect:/SorrentoMarina/login", page);
  }

  /**
   * Testa la classe in caso di credenziali errate per il responsabile ente
   */
  @Test
  public void testRespEnteModificaCredenzialiFailure(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("pass1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("pass2");
    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    mca = new ModificaCredenzialiAction();
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista());
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte(1, "Nome1", "Cognome1", "Email1","Username1","password1"));

    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali scorrette
   */
  @Test
  public void ModificaCredenzialiBadOldPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn(null);
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password21");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali scorrette
   */
  @Test
  public void ModificaCredenzialiBadNewPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("Password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn(null);

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  @Test
  public void ModificaCredenzialiLenghtOldPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password21");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali scorrette
   */
  @Test
  public void ModificaCredenzialiLenghtNewPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("Password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali errate
   */
  @Test
  public void ModificaCredenzialiFormatOldPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("pass");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password21");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /**
   * Testa la classe in caso di credenziali  scorrette
   */
  @Test
  public void ModificaCredenzialiFormatNewPassword(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("password1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("pass");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista(1,"Nome1", "Cognome1", "Email1", "Username1", "password1"));
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }
  /**
   * Testa la classe in caso di credenziali scorrette
   */
  @Test
  public void ModificaCredenzialiRespLidoPasswordNonCoincidono(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("pa1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password2");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista());
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido(1, "", "", "", "", "",1,1));
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte());

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  @Test
  public void ModificaCredenzialiRespEntePasswordNonCoincidono(){
    Mockito.when(mockReq.getParameter("oldPassword")).thenReturn("pa1");
    Mockito.when(mockReq.getParameter("newPassword")).thenReturn("Password2");

    ServletContext ctx = Mockito.mock(ServletContext.class);
    Mockito.when(ctx.getAttribute("db")).thenReturn(mockConnection);
    Mockito.when(mockReq.getServletContext()).thenReturn(ctx);
    Mockito.when(mockReq.getSession()).thenReturn(mockSession);
    Mockito.when(mockReq.getSession().getAttribute("utente")).thenReturn(new Turista());
    Mockito.when(mockReq.getSession().getAttribute("adminLido")).thenReturn(new ResponsabileLido());
    Mockito.when(mockReq.getSession().getAttribute("adminEnte")).thenReturn(new ResponsabileEnte(1, "", "", "", "", ""));

    mca = new ModificaCredenzialiAction();
    String page = this.mca.execute(mockReq, mockRes);
    assertEquals("/WEB-INF/views/profilo.jsp", page);
  }

  /*
   * The tests below use their own request and session mocks instead of the
   * static ones shared by the class, so that verify() only sees the
   * interactions of the test itself.
   */

  private static final String VALID_OLD = "sbagliata1";
  private static final String VALID_NEW = "nuovapass1";

  private HttpServletRequest requestWith(HttpSession session, DataSource db) {
    HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
    ServletContext ctx = Mockito.mock(ServletContext.class);
    when(ctx.getAttribute("db")).thenReturn(db);
    when(request.getServletContext()).thenReturn(ctx);
    when(request.getSession()).thenReturn(session);
    return request;
  }

  /**
   * Nessun utente in sessione: si torna alla pagina di login
   */
  @Test
  public void noUserInSessionShowsLogin() {
    HttpSession session = Mockito.mock(HttpSession.class);
    HttpServletRequest request = requestWith(session, mockConnection);
    when(request.getParameter("oldPassword")).thenReturn(VALID_OLD);
    when(request.getParameter("newPassword")).thenReturn(VALID_NEW);

    String page = new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals("/WEB-INF/views/login.jsp", page);
  }

  /**
   * Responsabile lido con password attuale errata: resta loggato e torna al profilo
   */
  @Test
  public void respLidoWrongOldPasswordKeepsSession() {
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(1, "Nome1", "Cognome1", "Email1", "Username1", "x", 1, 1));
    HttpServletRequest request = requestWith(session, mockConnection);
    when(request.getParameter("oldPassword")).thenReturn(VALID_OLD);
    when(request.getParameter("newPassword")).thenReturn(VALID_NEW);

    String page = new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals("redirect:/SorrentoMarina/profilo", page);
    verify(request).setAttribute("messaggio", "La password attuale non coincide, ricontrolla");
    verify(session, never()).removeAttribute("adminLido");
  }

  /**
   * Responsabile ente con password attuale errata: resta loggato e torna al profilo
   */
  @Test
  public void respEnteWrongOldPasswordKeepsSession() {
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("adminEnte"))
        .thenReturn(new ResponsabileEnte(1, "Nome1", "Cognome1", "Email1", "Username1", "x"));
    HttpServletRequest request = requestWith(session, mockConnection);
    when(request.getParameter("oldPassword")).thenReturn(VALID_OLD);
    when(request.getParameter("newPassword")).thenReturn(VALID_NEW);

    String page = new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals("redirect:/SorrentoMarina/profilo", page);
    verify(request).setAttribute("messaggio", "La password attuale non coincide, ricontrolla");
    verify(session, never()).removeAttribute("adminEnte");
  }

  /**
   * Errore del database: l'action non va in crash e rimanda al login
   */
  @Test
  public void databaseErrorFallsBackToLogin() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("utente"))
        .thenReturn(new Turista(1, "Nome1", "Cognome1", "Email1", "Username1", "x"));
    HttpServletRequest request = requestWith(session, brokenDb);
    when(request.getParameter("oldPassword")).thenReturn(VALID_OLD);
    when(request.getParameter("newPassword")).thenReturn(VALID_NEW);

    String page = new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals("/WEB-INF/views/login.jsp", page);
    verify(session, never()).removeAttribute("utente");
  }

  /**
   * Turista con password attuale corretta: viene scollegato e invitato a rifare il login
   */
  @Test
  public void turistaSuccessLogsOutAndShowsMessage() throws SQLException {
    // Arrange: fix the stored password, so the test does not depend on the
    // order in which the other tests of this class change it
    new TableTuristaManager(mockConnection).update(new Turista(1, "Nome1", "Cognome1",
        "Email1", "Username1", PasswordHasher.hash("password1")));
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("utente"))
        .thenReturn(new Turista(1, "Nome1", "Cognome1", "Email1", "Username1", "x"));
    HttpServletRequest request = requestWith(session, mockConnection);
    when(request.getParameter("oldPassword")).thenReturn("password1");
    when(request.getParameter("newPassword")).thenReturn("password21");

    String page = new ModificaCredenzialiAction().execute(request, Mockito.mock(HttpServletResponse.class));

    assertEquals("redirect:/SorrentoMarina/login", page);
    verify(session).removeAttribute("utente");
    verify(request).setAttribute("messaggio", "Accedi con le nuove credenziali");
  }
}
