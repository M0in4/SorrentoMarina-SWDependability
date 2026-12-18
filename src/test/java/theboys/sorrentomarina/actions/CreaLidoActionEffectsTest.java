package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.apache.commons.codec.digest.DigestUtils;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsLido.CreaLidoAction;
import theboys.sorrentomarina.managers.managersLido.TableLidoManager;
import theboys.sorrentomarina.managers.managersLido.TableServizioManager;
import theboys.sorrentomarina.managers.managersUtente.TableResponsabileLidoManager;
import theboys.sorrentomarina.models.modelsLido.Lido;
import theboys.sorrentomarina.models.modelsLido.Servizio;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileLido;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Checks the effects of CreaLidoAction: the error message for each invalid
 * field, the boundary values of the length checks and the data written to the
 * database.
 */
public class CreaLidoActionEffectsTest extends ActionSetupDB {

  private static final String FORM_PAGE = "/WEB-INF/views/creaLido.jsp";
  private static final String DASHBOARD_REDIRECT = "redirect:/SorrentoMarina/dashboardEnte";

  private HttpServletRequest request;
  private HttpServletResponse response;
  private final CreaLidoAction action = new CreaLidoAction();

  @BeforeEach
  public void createMocks() {
    request = Mockito.mock(HttpServletRequest.class);
    response = Mockito.mock(HttpServletResponse.class);
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(mockConnection);
    when(request.getServletContext()).thenReturn(context);
  }

  /**
   * Builds a valid form. Username and password have the minimum length, so a
   * stricter length check would reject them.
   */
  private static Map<String, String> validForm(String nomeLido, String username) {
    Map<String, String> form = new HashMap<>();
    form.put("nomeLido", nomeLido);
    form.put("indirizzoLido", "Via del Mare 1, Sorrento");
    form.put("emailLido", "lido@sorrento.it");
    form.put("telefonoLido", "081123456");
    form.put("logoLido", "/images/nuovo.jpg");
    form.put("prezzoLido", "12.5");
    form.put("righeLido", "3");
    form.put("colonneLido", "4");
    form.put("nomeResp", "Mario");
    form.put("cognomeResp", "Rossi");
    form.put("emailResp", "mario@sorrento.it");
    form.put("usernameResp", username);
    form.put("passwordResp", "Passwor1");
    return form;
  }

  private String submit(Map<String, String> form) {
    form.forEach((name, value) -> when(request.getParameter(name)).thenReturn(value));
    return action.execute(request, response);
  }

  @ParameterizedTest(name = "{0} = ''{1}''")
  @CsvSource(value = {
      "nomeLido,      NULL,          Nome del Lido non valido",
      "nomeLido,      '   ',         Nome del Lido non valido",
      "indirizzoLido, '   ',         Indirizzo del Lido non valido",
      "emailLido,     lido-sorrento, Email del lido non valida",
      "telefonoLido,  12345678,      Telefono del Lido non valido",
      "prezzoLido,    NULL,          Prezzo singolo non valido",
      "righeLido,     NULL,          Numero di righe del Lido non valido",
      "colonneLido,   NULL,          Numero di colonne del Lido non valido",
      "nomeResp,      '   ',         Nome del responsabile non valido",
      "cognomeResp,   '   ',         Cognome del responsabile non valido",
      "emailResp,     mario,         Email del responsabile non valido",
      "usernameResp,  mario,         Username del responsabile non valido",
      "passwordResp,  Passwo1,       Password del responsabile non valido",
      "passwordResp,  Password,      Password del responsabile non valido"
  }, nullValues = "NULL")
  public void invalidFieldShowsItsMessage(String field, String value, String message) {
    Map<String, String> form = validForm("Lido Errore", "mario1");
    form.put(field, value);

    String page = submit(form);

    assertEquals(FORM_PAGE, page);
    verify(request).setAttribute("messaggio", message);
  }

  @Test
  public void validFormStoresLidoServicesAndManager() throws SQLException {
    Map<String, String> form = validForm("Lido Effetti Uno", "effet1");
    form.put("servizio1", "on");
    form.put("servizio3", "on");
    form.put("servizio5", "on");
    form.put("servizio7", "on");

    String page = submit(form);

    assertEquals(DASHBOARD_REDIRECT, page);
    verify(response).setStatus(HttpServletResponse.SC_ACCEPTED);
    Lido lido = storedLido("Lido Effetti Uno");
    assertEquals("Via del Mare 1, Sorrento", lido.getIndirizzo());
    assertEquals("081123456", lido.getTelefono());
    assertEquals("lido@sorrento.it", lido.getEmail());
    assertEquals("/images/nuovo.jpg", lido.getLogo());
    assertEquals(12.5f, lido.getPrezzo_singolo());
    assertEquals(3, lido.getNum_righe());
    assertEquals(4, lido.getNum_colonne());

    Servizio servizio = linkedService(lido);
    assertTrue(servizio.isBar());
    assertFalse(servizio.isRistorante());
    assertTrue(servizio.isAnimazione());
    assertFalse(servizio.isWifi());
    assertTrue(servizio.isCabina());
    assertFalse(servizio.isBeach_volley());
    assertTrue(servizio.isCanoa());

    Optional<ResponsabileLido> manager = new TableResponsabileLidoManager(mockConnection)
        .findResponsabileLido("effet1", DigestUtils.sha1Hex("Passwor1"));
    assertTrue(manager.isPresent(), "The manager is stored with the hashed password");
    assertEquals(lido.getId(), manager.get().getId_lido());
  }

  @Test
  public void validFormWithoutLogoStoresOtherServices() throws SQLException {
    Map<String, String> form = validForm("Lido Effetti Due", "effet2");
    form.put("logoLido", null);
    form.put("servizio2", "on");
    form.put("servizio4", "on");
    form.put("servizio6", "on");

    String page = submit(form);

    assertEquals(DASHBOARD_REDIRECT, page);
    Lido lido = storedLido("Lido Effetti Due");
    assertEquals("", lido.getLogo(), "A missing logo is stored as an empty string");

    Servizio servizio = linkedService(lido);
    assertFalse(servizio.isBar());
    assertTrue(servizio.isRistorante());
    assertFalse(servizio.isAnimazione());
    assertTrue(servizio.isWifi());
    assertFalse(servizio.isCabina());
    assertTrue(servizio.isBeach_volley());
    assertFalse(servizio.isCanoa());
  }

  @Test
  public void databaseErrorShowsTheFormAgain() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    ServletContext brokenContext = Mockito.mock(ServletContext.class);
    when(brokenContext.getAttribute("db")).thenReturn(brokenDb);
    when(request.getServletContext()).thenReturn(brokenContext);

    String page = submit(validForm("Lido Senza Database", "nodb01"));

    assertEquals(FORM_PAGE, page);
  }

  private static Lido storedLido(String nome) throws SQLException {
    List<Lido> found = new TableLidoManager(mockConnection).retriveByName(nome);
    assertEquals(1, found.size(), "Exactly one lido is created");
    return found.get(0);
  }

  /**
   * Returns the service linked to the lido and checks that it is the last one
   * created, so the lido points to the new service and not to the default one.
   */
  private static Servizio linkedService(Lido lido) throws SQLException {
    List<Servizio> servizi = new TableServizioManager(mockConnection).retriveAll();
    Servizio last = servizi.get(servizi.size() - 1);
    assertEquals(last.getId(), lido.getId_servizi());
    return last;
  }
}
