package theboys.sorrentomarina.e2e.gestioneRecensione;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;

/** Creazione di una recensione. */
public class TestCreazioneRecensione extends SystemTestCase {

  /** La nuova recensione compare tra quelle del lido. */
  @Test
  public void testCreazioneRecensione() {
    String contenuto = "Ottima esperienza " + System.currentTimeMillis();
    login("turista", "Password2");
    open("/lido?id=8");
    open("/recensioniLido");
    driver.findElement(By.name("AggiungiRecensione")).click();
    waiting().until(urlContains("/formRecensione"));

    fill("contenutoRecensione", contenuto);
    submit(driver.findElement(By.id("addRecensione")));

    assertTrue(pageContains("RECENSIONI"));
    assertTrue(pageContains(contenuto));
  }
}
