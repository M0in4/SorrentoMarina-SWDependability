package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsPrenotazione.MostraDashboardEnteAction;
import theboys.sorrentomarina.managers.managersPrenotazione.TablePrenotazioneManager;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileEnte;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Checks the data that MostraDashboardEnteAction puts in the request: the
 * share of bookings for each weekday, the totals and the lists.
 */
public class MostraDashboardEnteActionEffectsTest extends ActionSetupDB {

  /**
   * The seed data has one booking on Tuesday, Wednesday, Thursday and Sunday
   * and none on the other days. These bookings give every day at least two,
   * so 100 * n and 100 / n give different results.
   */
  private static final String[] EXTRA_BOOKINGS = {
      "('2020-06-08','2020-06-08',1,10,'MO0001',1,1)",
      "('2020-06-15','2020-06-15',1,10,'MO0002',1,1)",
      "('2020-06-16','2020-06-16',1,10,'TU0001',1,1)",
      "('2020-06-17','2020-06-17',1,10,'WE0001',1,1)",
      "('2020-06-18','2020-06-18',1,10,'TH0001',1,1)",
      "('2020-06-21','2020-06-21',1,10,'SU0001',1,1)",
      "('2020-06-12','2020-06-12',1,10,'FR0001',1,1)",
      "('2020-06-19','2020-06-19',1,10,'FR0002',1,1)",
      "('2020-06-13','2020-06-13',1,10,'SA0001',1,1)",
      "('2020-06-20','2020-06-20',1,10,'SA0002',1,1)",
      "('2020-06-27','2020-06-27',1,10,'SA0003',1,1)"
  };
  private static final String[][] DAYS = {
      {"lun", "Monday"}, {"mar", "Tuesday"}, {"mer", "Wednesday"}, {"gio", "Thursday"},
      {"ven", "Friday"}, {"sab", "Saturday"}, {"dom", "Sunday"}
  };

  private HttpServletRequest request;
  private HttpSession session;

  @BeforeAll
  public static void addBookingsOnEveryDay() throws SQLException {
    try (Connection connection = mockConnection.getConnection();
         Statement statement = connection.createStatement()) {
      for (String values : EXTRA_BOOKINGS) {
        statement.execute("INSERT INTO PRENOTAZIONE(data_inizio, data_fine, num_posti, costo, "
            + "codice, id_lido, id_turista) VALUES " + values);
      }
    }
  }

  @BeforeEach
  public void createMocks() {
    request = Mockito.mock(HttpServletRequest.class);
    session = Mockito.mock(HttpSession.class);
    when(request.getSession()).thenReturn(session);
    when(session.getAttribute("adminEnte")).thenReturn(new ResponsabileEnte(1, "", "", "", "", ""));
    useDatabase(mockConnection);
  }

  private void useDatabase(DataSource dataSource) {
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(dataSource);
    when(request.getServletContext()).thenReturn(context);
  }

  private String execute() {
    return new MostraDashboardEnteAction().execute(request, Mockito.mock(HttpServletResponse.class));
  }

  @Test
  public void dashboardShowsTheShareOfEachWeekday() throws SQLException {
    Map<String, Integer> affluenza = new TablePrenotazioneManager(mockConnection).getAffluenza();
    int total = 0;
    for (String[] day : DAYS) {
      total += affluenza.getOrDefault(day[1], 0);
    }

    String page = execute();

    assertEquals("/WEB-INF/views/respEnteDashboard.jsp", page);
    for (String[] day : DAYS) {
      int expected = (100 * affluenza.getOrDefault(day[1], 0)) / total;
      verify(request).setAttribute(day[0], expected);
    }
  }

  @Test
  public void dashboardShowsTotalsAndLists() throws SQLException {
    TablePrenotazioneManager prenotazioni = new TablePrenotazioneManager(mockConnection);
    float expectedIncome = prenotazioni.incassoConsorzio();
    int expectedBookings = prenotazioni.prenotazioniTotali();

    execute();

    verify(request).setAttribute("incassoTotale", expectedIncome);
    verify(request).setAttribute("numeroPrenotazioni", expectedBookings);
    verify(request).setAttribute(eq("lidiEnte"), argThat(list -> ((List<?>) list).size() == 4));
    verify(request).setAttribute(eq("mapPrenotazioni"),
        argThat(list -> ((List<?>) list).size() == expectedBookings));
  }

  @Test
  public void databaseErrorShowsErrorPage() throws SQLException {
    DataSource brokenDb = Mockito.mock(DataSource.class);
    when(brokenDb.getConnection()).thenThrow(new SQLException("database non raggiungibile"));
    useDatabase(brokenDb);

    assertEquals("/WEB-INF/views/500.jsp", execute());
  }
}
