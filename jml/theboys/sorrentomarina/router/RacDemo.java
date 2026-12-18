package theboys.sorrentomarina.router;

import java.util.HashMap;

import theboys.sorrentomarina.actions.actionsUtils.NotFoundAction;
import theboys.sorrentomarina.models.modelsLido.Lido;
import theboys.sorrentomarina.models.modelsLido.Servizio;
import theboys.sorrentomarina.models.modelsPrenotazione.Ombrellone;
import theboys.sorrentomarina.models.modelsPrenotazione.Prenotazione;

/**
 * Esegue le classi con specifiche JML sotto RAC (Lab 5).
 * Si compila con openjml -rac, non fa parte della build Maven.
 */
public class RacDemo {
  public static void main(String[] args) {
    System.out.println("1. Uso corretto");
    Router router = new Router(new HashMap<>());
    router.get("/home", new NotFoundAction());
    System.out.println("   route sconosciuta: " + router.handleRoute(HttpMethod.POST, "/x").getClass().getSimpleName());
    Servizio servizio = new Servizio(false);
    System.out.println("   isAllFalse: " + servizio.isAllFalse());
    servizio.setBar(true);
    System.out.println("   isAllFalse dopo setBar: " + servizio.isAllFalse());
    Lido lido = new Lido(1, "Lido", "Via Marina", "081", "a@b.it", "logo.png", 10f, 5, 6, 1, 1);
    Prenotazione prenotazione = new Prenotazione("2026-07-01", "2026-07-02", 2, 20f, "ABC", 1, 1);
    Ombrellone ombrellone = new Ombrellone(1, 2, 3, 1);
    System.out.println("   " + lido.getNome() + ", " + prenotazione.getNum_posti() + " posti, ombrellone riga " + ombrellone.getNum_riga());

    System.out.println("2. addRoute con action null (come RouterTest)");
    router.addRoute(HttpMethod.GET, "/someUrl", null);

    System.out.println("3. Prezzo negativo");
    lido.setPrezzo_singolo(-5f);

    System.out.println("4. Prenotazione con -1 posti");
    new Prenotazione("2026-07-01", "2026-07-02", -1, 20f, "ABC", 1, 1);

    System.out.println("5. Ombrellone in riga negativa");
    ombrellone.setNum_riga(-1);
    System.out.println("Fine");
  }
}
