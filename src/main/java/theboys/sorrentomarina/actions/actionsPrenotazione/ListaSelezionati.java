package theboys.sorrentomarina.actions.actionsPrenotazione;

import theboys.sorrentomarina.actions.actionsUtils.Action;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
/**
 * @author theboys
 */
public class ListaSelezionati implements Action {

  /**
   * Setta nella sessione i posti selezionati e i giorni
   *
   * @param request the request
   * @param response the response
   * @return "ajax"; lo stato della risposta è 400 se i parametri non sono validi
   */
  @Override
  public String execute(HttpServletRequest request, HttpServletResponse response) {

    String lista = request.getParameter("lista");
    if (lista == null) {
      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
      return "ajax";
    }
    try {
      int giorni = Integer.parseInt(request.getParameter("giorni"));
      request.getSession().setAttribute("postiSelezionati", lista.split(","));
      request.getSession().setAttribute("giorni", giorni);
    } catch (NumberFormatException e) {
      response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
    }
    return "ajax";
  }
}
