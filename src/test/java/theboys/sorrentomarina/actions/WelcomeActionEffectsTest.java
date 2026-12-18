package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.ArgumentCaptor;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsLido.WelcomeAction;
import theboys.sorrentomarina.managers.managersLido.TableLidoManager;
import theboys.sorrentomarina.models.modelsLido.Lido;
import theboys.sorrentomarina.models.modelsLido.Servizio;

import javax.sql.DataSource;
import java.sql.SQLException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Checks which list WelcomeAction puts in the request for a search by name,
 * a search by service and a page without filters.
 */
public class WelcomeActionEffectsTest extends ActionSetupDB {

  private static final String INDEX_PAGE = "/WEB-INF/views/index.jsp";

  private HttpServletRequest request;
  private HttpServletResponse response;

  @BeforeEach
  public void createMocks() {
    request = Mockito.mock(HttpServletRequest.class);
    response = Mockito.mock(HttpServletResponse.class);
    useDatabase(mockConnection);
  }

  private void useDatabase(DataSource dataSource) {
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(dataSource);
    when(request.getServletContext()).thenReturn(context);
  }

  private String execute() {
    return new WelcomeAction().execute(request, response);
  }

  @SuppressWarnings("unchecked")
  private List<Lido> listIn(String attribute) {
    ArgumentCaptor<Object> captor = ArgumentCaptor.forClass(Object.class);
    verify(request).setAttribute(eq(attribute), captor.capture());
    return (List<Lido>) captor.getValue();
  }

  private static List<Integer> ids(List<Lido> lidi) {
    return lidi.stream().map(Lido::getId).toList();
  }

  @Test
  public void searchByNameShowsMatchingLidi() {
    when(request.getParameter("nomeRicerca")).thenReturn("Nettuno");

    String page = execute();

    assertEquals(INDEX_PAGE, page);
    assertEquals(List.of(3), ids(listIn("lidoRicerca")));
    verify(request, never()).setAttribute(eq("listaLidiTotali"), any());
    verify(response, times(2)).setStatus(HttpServletResponse.SC_ACCEPTED);
  }

  @Test
  public void emptySearchShowsAllLidi() throws SQLException {
    when(request.getParameter("nomeRicerca")).thenReturn("");
    List<Integer> all = ids(new TableLidoManager(mockConnection).retriveAll());

    String page = execute();

    assertEquals(INDEX_PAGE, page);
    assertEquals(all, ids(listIn("listaLidiTotali")));
    verify(request, never()).setAttribute(eq("lidoRicerca"), any());
    verify(request, never()).setAttribute(eq("listaLidiServizi"), any());
    verify(response, times(2)).setStatus(HttpServletResponse.SC_ACCEPTED);
  }

  @ParameterizedTest(name = "servizio{0}")
  @ValueSource(ints = {1, 2, 3, 4, 5, 6, 7})
  public void searchByOneServiceShowsLidiWithThatService(int number) throws SQLException {
    when(request.getParameter("servizio" + number)).thenReturn("on");
    Servizio onlyThisService = new Servizio(number == 1, number == 2, number == 3, number == 4,
        number == 5, number == 6, number == 7);
    List<Integer> expected = ids(new TableLidoManager(mockConnection).retriveByServizi(onlyThisService));

    String page = execute();

    assertEquals(INDEX_PAGE, page);
    assertEquals(expected, ids(listIn("listaLidiServizi")));
    verify(request, never()).setAttribute(eq("listaLidiTotali"), any());
  }

  @Test
  public void databaseErrorShowsErrorPage() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    useDatabase(brokenDb);

    assertEquals("/WEB-INF/views/500.jsp", execute());
  }
}
