package theboys.sorrentomarina.router;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for the FrontController: every HTTP request of the application
 * goes through it. The servlet container, the request and the response are
 * replaced by Mockito mocks, so no Tomcat and no database are needed.
 *
 * @author theboys
 */
@ExtendWith(MockitoExtension.class)
public class FrontControllerTest {

  private static final String VIEWS = "/WEB-INF/views/";

  @Mock
  private ServletConfig config;
  @Mock
  private ServletContext context;
  @Mock
  private HttpServletRequest request;
  @Mock
  private HttpServletResponse response;
  @Mock
  private HttpSession session;
  @Mock
  private RequestDispatcher dispatcher;

  private FrontController frontController;

  /**
   * Initializes the servlet as the container would, with a mocked config.
   */
  @BeforeEach
  public void setUp() throws ServletException {
    when(config.getServletContext()).thenReturn(context);
    frontController = new FrontController();
    frontController.init(config);
  }

  @Test
  @DisplayName("init publishes the data source in the servlet context")
  public void initStoresDataSourceInContext() {
    verify(context).setAttribute(eq("db"), any());
  }

  @Test
  @DisplayName("GET on a view route forwards to the JSP")
  public void getViewRouteForwardsToJsp() throws ServletException, IOException {
    when(request.getPathInfo()).thenReturn("/info");
    when(request.getRequestDispatcher(VIEWS + "info.jsp")).thenReturn(dispatcher);

    frontController.doGet(request, response);

    verify(response).setStatus(HttpServletResponse.SC_ACCEPTED);
    verify(dispatcher).forward(request, response);
    verify(response, never()).sendRedirect(anyString());
  }

  @Test
  @DisplayName("GET on a redirect route sends a redirect without forwarding")
  public void getRedirectRouteSendsRedirect() throws ServletException, IOException {
    when(request.getPathInfo()).thenReturn("/logout");
    when(request.getSession()).thenReturn(session);

    frontController.doGet(request, response);

    verify(session).removeAttribute("utente");
    verify(response).sendRedirect("/SorrentoMarina/");
    verify(request, never()).getRequestDispatcher(anyString());
  }

  @Test
  @DisplayName("POST on an ajax route neither forwards nor redirects")
  public void postAjaxRouteWritesNoView() throws ServletException, IOException {
    when(request.getPathInfo()).thenReturn("/listaSelezionati");
    when(request.getParameter("lista")).thenReturn("1,2");
    when(request.getParameter("giorni")).thenReturn("3");
    when(request.getSession()).thenReturn(session);

    frontController.doPost(request, response);

    verify(session).setAttribute("giorni", 3);
    verify(request, never()).getRequestDispatcher(anyString());
    verify(response, never()).sendRedirect(anyString());
  }

  @Test
  @DisplayName("GET on an unknown route shows the 404 page")
  public void unknownRouteShowsNotFound() throws ServletException, IOException {
    when(request.getPathInfo()).thenReturn("/inesistente");
    when(request.getRequestDispatcher(VIEWS + "404.jsp")).thenReturn(dispatcher);

    frontController.doGet(request, response);

    verify(response).setStatus(HttpServletResponse.SC_NOT_FOUND);
    verify(dispatcher).forward(request, response);
  }

  @Test
  @DisplayName("POST on a GET-only route shows the 404 page")
  public void wrongMethodShowsNotFound() throws ServletException, IOException {
    when(request.getPathInfo()).thenReturn("/info");
    when(request.getRequestDispatcher(VIEWS + "404.jsp")).thenReturn(dispatcher);

    frontController.doPost(request, response);

    verify(response).setStatus(HttpServletResponse.SC_NOT_FOUND);
    verify(dispatcher).forward(request, response);
  }
}
