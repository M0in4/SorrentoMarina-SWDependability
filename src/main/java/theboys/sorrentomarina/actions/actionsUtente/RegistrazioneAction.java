package theboys.sorrentomarina.actions.actionsUtente;

import theboys.sorrentomarina.actions.actionsUtils.InputValidator;
import theboys.sorrentomarina.actions.actionsUtils.ChainableAction;
import theboys.sorrentomarina.managers.managersUtente.TableTuristaManager;
import theboys.sorrentomarina.managers.managersUtente.TuristaManager;
import theboys.sorrentomarina.managers.managersUtils.PasswordHasher;
import theboys.sorrentomarina.models.modelsUtente.Turista;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.sql.SQLException;

/**
 * @author theboys
 */
public class RegistrazioneAction extends ChainableAction {

  /**
   * Esegue la registrazione dell'utente, previo controllo dei campi
   *
   * @param request  la request
   * @param response la response
   * @return ritorna nell'index se la registrazione è andata a buon fine o un errore altrimenti
   * @author Francesco Pio Covino
   */
  @Override
  public String execute(HttpServletRequest request, HttpServletResponse response) {
    //controlliamo i parametri anche lato server
    String username = request.getParameter("username");
    if (!(username != null && username.length() >= 6 && username.matches("^[0-9a-zA-Z]+$"))) {
      request.setAttribute("messaggio", "Campo Username non valido");
      return view("registrazione");
    }

    String password = request.getParameter("password");
    if (!(password != null && password.length() >= 8 && !password.toUpperCase().equals(password)
        && !password.toLowerCase().equals(password) && InputValidator.containsDigit(password))) {
      request.setAttribute("messaggio", "Campo Password non valido");
      return view("registrazione");
    }

    String passwordConferma = request.getParameter("passwordConferma");
    if (!password.equals(passwordConferma)) {
      request.setAttribute("messaggio", "Password e Conferma non coincidono");
      return view("registrazione");
    }

    String nome = request.getParameter("nome");
    if (!(nome != null && nome.trim().length() > 0 && nome.matches("^[ a-zA-Z\u00C0-\u00ff]+$"))) {
      request.setAttribute("messaggio", "Campo Nome non valido");
      return view("registrazione");
    }

    String cognome = request.getParameter("cognome");
    if (!(cognome != null && cognome.trim().length() > 0
        &&
        cognome.matches("^[ a-zA-Z\u00C0-\u00ff]+$"))) {
      request.setAttribute("messaggio", "Campo Cognome non valido");
      return view("registrazione");
    }

    String email = request.getParameter("email");
    if (!InputValidator.isEmail(email)) {
      request.setAttribute("messaggio", "Campo Email non valido");
      return view("registrazione");
    }
    //dopo aver controllato i campi passiamo alla memorizzazione del turista vero

    try {
      TuristaManager tm = new TableTuristaManager(this.getSource(request));
      tm.create(nome, cognome, email, username, PasswordHasher.hash(password));
      // Read the user back: the session needs the id, and must not hold the clear-text password
      Turista turista = tm.findTurista(username, password)
          .orElseThrow(() -> new SQLException("Registered user not found"));
      request.getSession().setAttribute("utente", turista);
      return redirect("/SorrentoMarina/");

    } catch (SQLException e) {
      request.setAttribute("messaggio", "Non hai riempito correttamente i campi");
      return view("registrazione");
    }
  }
}
