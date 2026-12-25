package theboys.sorrentomarina.actions;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.Mockito;
import theboys.sorrentomarina.actions.actionsAnnuncio.EliminaAnnuncioRespLido;
import theboys.sorrentomarina.actions.actionsAnnuncio.ModificaAnnuncioRespLidoAction;
import theboys.sorrentomarina.actions.actionsLido.RimuoviLidoAction;
import theboys.sorrentomarina.actions.actionsPrenotazione.ListaSelezionati;
import theboys.sorrentomarina.actions.actionsRecensione.RimuoviRecensioneAction;
import theboys.sorrentomarina.actions.actionsUtils.Action;
import theboys.sorrentomarina.models.modelsUtente.ResponsabileLido;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/** Numeric parameters that are missing or are not numbers must not raise an exception. */
public class InvalidIdTest extends ActionSetupDB {

  private final HttpServletRequest request = Mockito.mock(HttpServletRequest.class);
  private final HttpServletResponse response = Mockito.mock(HttpServletResponse.class);
  private final HttpSession session = Mockito.mock(HttpSession.class);

  static Stream<Action> actionsWithId() {
    return Stream.of(new EliminaAnnuncioRespLido(), new ModificaAnnuncioRespLidoAction(),
        new RimuoviLidoAction(), new RimuoviRecensioneAction());
  }

  @ParameterizedTest
  @MethodSource("actionsWithId")
  public void textIdShowsErrorPage(Action action) {
    assertEquals("/WEB-INF/views/500.jsp", executeWithId(action, "abc"));
  }

  @ParameterizedTest
  @MethodSource("actionsWithId")
  public void missingIdShowsErrorPage(Action action) {
    assertEquals("/WEB-INF/views/500.jsp", executeWithId(action, null));
  }

  @Test
  public void selectedSeatsAreStoredInTheSession() {
    selectSeats("1_1,2_3", "2");

    verify(session).setAttribute(eq("postiSelezionati"),
        argThat(seats -> seats instanceof String[] s && s.length == 2 && "2_3".equals(s[1])));
    verify(session).setAttribute("giorni", 2);
    verify(response, never()).setStatus(anyInt());
  }

  @Test
  public void invalidDaysAreABadRequest() {
    selectSeats("1_1", "abc");

    verify(response).setStatus(HttpServletResponse.SC_BAD_REQUEST);
    verify(session, never()).setAttribute(anyString(), any());
  }

  @Test
  public void missingSeatsAreABadRequest() {
    selectSeats(null, "2");

    verify(response).setStatus(HttpServletResponse.SC_BAD_REQUEST);
    verify(session, never()).setAttribute(anyString(), any());
  }

  private void selectSeats(String seats, String days) {
    when(request.getSession()).thenReturn(session);
    when(request.getParameter("lista")).thenReturn(seats);
    when(request.getParameter("giorni")).thenReturn(days);

    assertEquals("ajax", new ListaSelezionati().execute(request, response));
  }

  private String executeWithId(Action action, String id) {
    ServletContext context = Mockito.mock(ServletContext.class);
    when(context.getAttribute("db")).thenReturn(mockConnection);
    when(request.getServletContext()).thenReturn(context);
    when(request.getSession()).thenReturn(session);
    when(session.getAttribute("adminLido"))
        .thenReturn(new ResponsabileLido(1, "", "", "", "", "", 1, 1));
    when(request.getParameter("titolo")).thenReturn("Titolo");
    when(request.getParameter("foto")).thenReturn("/images/foto1.jpg");
    when(request.getParameter("contenuto")).thenReturn("Contenuto");
    when(request.getParameter("id")).thenReturn(id);
    return action.execute(request, response);
  }
}
