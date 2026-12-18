package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsLido.ModificaLidoAction;
import theboys.sorrentomarina.managers.managersLido.TableLidoManager;
import theboys.sorrentomarina.managers.managersLido.TableServizioManager;
import theboys.sorrentomarina.models.modelsLido.Lido;
import theboys.sorrentomarina.models.modelsLido.Servizio;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileLido;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Checks the effects of ModificaLidoAction: the error message for each invalid
 * field, the boundary values of the length checks and the data written to the
 * database for the lido of the logged manager.
 */
public class ModificaLidoActionEffectsTest extends ActionSetupDB {

  private static final int LIDO_ID = 2;
  private static final String FORM_PAGE = "/WEB-INF/views/respLidoModifica.jsp";
  private static final String DASHBOARD_REDIRECT = "redirect:/SorrentoMarina/dashboard";

  private HttpServletRequest request;
  private HttpServletResponse response;
  private final ModificaLidoAction action = new ModificaLidoAction();

  @BeforeEach
  public void createMocks() {
    request = Mockito.mock(HttpServletRequest.class);
    response = Mockito.mock(HttpServletResponse.class);
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(mockConnection);
    when(request.getServletContext()).thenReturn(context);
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(2, "Nome", "Cognome", "", "", "", LIDO_ID, 1));
    when(request.getSession()).thenReturn(session);
  }

  /**
   * Builds a valid form. Phone and logo have the minimum accepted length, so a
   * stricter length check would reject them.
   */
  private static Map<String, String> validForm() {
    Map<String, String> form = new HashMap<>();
    form.put("nomeLido", "Lido Modificato");
    form.put("indirizzoLido", "Via Nuova 2, Sorrento");
    form.put("emailLido", "modificato@sorrento.it");
    form.put("telefonoLido", "081765432");
    form.put("logoLido", "/images/ab.jpg");
    form.put("prezzoLido", "19.5");
    form.put("righeLido", "8");
    form.put("colonneLido", "9");
    return form;
  }

  private String submit(Map<String, String> form) {
    form.forEach((name, value) -> when(request.getParameter(name)).thenReturn(value));
    return action.execute(request, response);
  }

  @ParameterizedTest(name = "{0} = ''{1}''")
  @CsvSource(value = {
      "nomeLido,      NULL,           Nome del Lido non valido",
      "nomeLido,      '   ',          Nome del Lido non valido",
      "indirizzoLido, '   ',          Indirizzo del Lido non valido",
      "emailLido,     modificato,     Email del lido non valida",
      "telefonoLido,  12345678,       Telefono del Lido non valido",
      "logoLido,      /images/a.jpg,  Path logo del Lido non valido",
      "prezzoLido,    NULL,           Prezzo singolo non valido",
      "righeLido,     NULL,           Numero di righe del Lido non valido",
      "colonneLido,   NULL,           Numero di colonne del Lido non valido"
  }, nullValues = "NULL")
  public void invalidFieldShowsItsMessage(String field, String value, String message) {
    Map<String, String> form = validForm();
    form.put(field, value);

    String page = submit(form);

    assertEquals(FORM_PAGE, page);
    verify(response).setStatus(HttpServletResponse.SC_ACCEPTED);
    verify(request).setAttribute("messaggio", message);
  }

  @Test
  public void validFormUpdatesLidoAndOddServices() throws SQLException {
    Map<String, String> form = validForm();
    form.put("servizio1", "on");
    form.put("servizio3", "on");
    form.put("servizio5", "on");
    form.put("servizio7", "on");

    String page = submit(form);

    assertEquals(DASHBOARD_REDIRECT, page);
    Lido lido = new TableLidoManager(mockConnection).retriveById(LIDO_ID);
    assertEquals("Lido Modificato", lido.getNome());
    assertEquals("Via Nuova 2, Sorrento", lido.getIndirizzo());
    assertEquals("modificato@sorrento.it", lido.getEmail());
    assertEquals("081765432", lido.getTelefono());
    assertEquals("/images/ab.jpg", lido.getLogo());
    assertEquals(19.5f, lido.getPrezzo_singolo());
    assertEquals(8, lido.getNum_righe());
    assertEquals(9, lido.getNum_colonne());

    Servizio servizio = new TableServizioManager(mockConnection).retriveById(lido.getId_servizi());
    assertTrue(servizio.isBar());
    assertFalse(servizio.isRistorante());
    assertTrue(servizio.isAnimazione());
    assertFalse(servizio.isWifi());
    assertTrue(servizio.isCabina());
    assertFalse(servizio.isBeach_volley());
    assertTrue(servizio.isCanoa());
  }

  @Test
  public void validFormUpdatesEvenServices() throws SQLException {
    Map<String, String> form = validForm();
    form.put("servizio2", "on");
    form.put("servizio4", "on");
    form.put("servizio6", "on");

    String page = submit(form);

    assertEquals(DASHBOARD_REDIRECT, page);
    Lido lido = new TableLidoManager(mockConnection).retriveById(LIDO_ID);
    Servizio servizio = new TableServizioManager(mockConnection).retriveById(lido.getId_servizi());
    assertFalse(servizio.isBar());
    assertTrue(servizio.isRistorante());
    assertFalse(servizio.isAnimazione());
    assertTrue(servizio.isWifi());
    assertFalse(servizio.isCabina());
    assertTrue(servizio.isBeach_volley());
    assertFalse(servizio.isCanoa());
  }

  @Test
  public void missingLidoShowsTheFormAgain() {
    HttpSession session = Mockito.mock(HttpSession.class);
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(99, "Nome", "Cognome", "", "", "", 999, 1));
    when(request.getSession()).thenReturn(session);

    String page = submit(validForm());

    assertEquals(FORM_PAGE, page);
  }
}
