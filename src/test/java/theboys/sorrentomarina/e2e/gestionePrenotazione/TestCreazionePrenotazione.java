package theboys.sorrentomarina.e2e.gestionePrenotazione;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import theboys.sorrentomarina.e2e.SystemTestCase;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openqa.selenium.support.ui.ExpectedConditions.attributeContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;
import static org.openqa.selenium.support.ui.ExpectedConditions.urlContains;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOfElementLocated;

/** Prenotazione di un ombrellone. */
public class TestCreazionePrenotazione extends SystemTestCase {

  /** Un visitatore senza account completa i quattro passi della prenotazione. */
  @Test
  public void testCreazionePrenotazione() {
    // Different days at every run: an umbrella already booked cannot be selected
    LocalDate start = LocalDate.of(2030, 1, 1)
        .plusDays(System.currentTimeMillis() / 1000 % 100_000);
    open("/lido?id=8");
    open("/mostraPrenotazione1");

    // Dates and seats: the select is hidden by a jQuery plugin, so the values are set by script
    setValue("dataInizio", start.toString());
    setValue("dataFine", start.plusDays(2).toString());
    setValue("numPosti", "2");
    click("next");

    // One umbrella for two people. The page must be still: a running request would clear the
    // selection, and a running animation would move the umbrella away from the click
    waiting().until(elementToBeClickable(By.id("1_1")));
    waiting().until(browser -> runScript(
        "return jQuery.active === 0 && jQuery(':animated').length === 0;"));
    click("1_1");
    waiting().until(attributeContains(By.id("1_1"), "class", "selected"));
    click("next3");

    waiting().until(visibilityOfElementLocated(By.id("nome")));
    fill("nome", "Cosimo");
    fill("cognome", "Taralli");
    fill("email", "cosimo.taralli@example.com");
    click("next4");

    waiting().until(visibilityOfElementLocated(By.id("intestatario")));
    fill("intestatario", "Cosimo");
    fill("numCarta", "0000-0000-0000-0000");
    fill("dataScadenza", "12/30");
    fill("cvv", "000");
    click("next5");

    waiting().until(urlContains("/eseguiPrenotazione1"));
    assertTrue(pageContains("PRENOTAZIONE CONFERMATA"));
  }

  private void click(String id) {
    waiting().until(elementToBeClickable(By.id(id))).click();
  }

  private void setValue(String id, String value) {
    runScript(
        "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));",
        driver.findElement(By.id(id)), value);
  }
}
