package theboys.sorrentomarina.router;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Unit tests for the RootServlet, which sends the site root to the FrontController.
 *
 * @author theboys
 */
@ExtendWith(MockitoExtension.class)
public class RootServletTest {

  @Mock
  private HttpServletRequest request;
  @Mock
  private HttpServletResponse response;

  private final RootServlet rootServlet = new RootServlet();

  @BeforeEach
  public void setUp() {
    when(request.getContextPath()).thenReturn("/app");
  }

  @Test
  @DisplayName("GET on the root redirects to the FrontController")
  public void getRedirectsToFrontController() throws ServletException, IOException {
    rootServlet.doGet(request, response);

    verify(response).sendRedirect("/app/SorrentoMarina/");
  }

  @Test
  @DisplayName("POST on the root redirects like GET")
  public void postRedirectsToFrontController() throws ServletException, IOException {
    rootServlet.doPost(request, response);

    verify(response).sendRedirect("/app/SorrentoMarina/");
  }
}
