package theboys.sorrentomarina.e2e.gestioneAnnuncio;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import theboys.sorrentomarina.e2e.SystemTestCase;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.openqa.selenium.support.ui.ExpectedConditions.elementToBeClickable;

/** Modifica di un annuncio. */
public class TestModificaAnnuncio extends SystemTestCase {

  /** Il nuovo contenuto compare tra gli annunci del lido. */
  @Test
  public void testModificaAnnuncio() {
    login("rootLido", "Password3");
    open("/annunciRespLido");
    String contenuto = "Il direttore dice: " + System.currentTimeMillis();
    driver.findElement(By.name("modifica14")).click();
    WebElement form = driver.findElement(By.cssSelector("#collapseModifica14 form"));
    WebElement field = form.findElement(By.name("contenuto"));
    waiting().until(elementToBeClickable(field));
    field.clear();
    field.sendKeys(contenuto);
    submit(form);
    assertTrue(pageContains("Dashboard"));

    open("/annunciRespLido");
    assertTrue(pageContains(contenuto));
  }
}
