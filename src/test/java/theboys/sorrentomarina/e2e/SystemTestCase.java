package theboys.sorrentomarina.e2e;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Base class of the end-to-end tests: opens Chrome without a window and offers the common steps.
 *
 * <p>The tests need the application with the data of {@code src/test/resources/e2e/02-e2e-data.sql}.
 * They run with {@code mvn test -Pe2e}, see testing.md.
 *
 * @author theboys
 */
public abstract class SystemTestCase {

  /** Address of the application, for example -De2e.baseUrl=http://localhost:8081/SorrentoMarina. */
  private static final String BASE_URL =
      System.getProperty("e2e.baseUrl", "http://localhost:8080/SorrentoMarina");
  private static final Duration TIMEOUT = Duration.ofSeconds(15);

  protected static WebDriver driver;

  @BeforeAll
  public static void openBrowser() {
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--headless=new", "--window-size=1400,1200");
    driver = new ChromeDriver(options);
  }

  @AfterAll
  public static void closeBrowser() {
    if (driver != null) {
      driver.quit();
    }
  }

  /** Each test starts without a logged user. */
  @BeforeEach
  public void startNewSession() {
    open("/login");
    driver.manage().deleteAllCookies();
  }

  protected static String url(String path) {
    return BASE_URL + path;
  }

  protected void open(String path) {
    driver.get(url(path));
  }

  protected void login(String username, String password) {
    open("/login");
    fill("username", username);
    fill("password", password);
    submit("LoginForm");
  }

  protected void fill(String fieldName, String value) {
    WebElement field = driver.findElement(By.name(fieldName));
    field.clear();
    field.sendKeys(value);
  }

  /** Submits a form, skipping the checks of the browser, and waits for the next page. */
  protected void submit(String formName) {
    submit(driver.findElement(By.name(formName)));
  }

  protected void submit(WebElement form) {
    runScript("window.previousPage = true;");
    form.submit();
    // While the page changes Chrome can answer with an error: ask again until the new one is ready
    waiting().ignoring(WebDriverException.class).until(browser -> runScript(
        "return !window.previousPage && document.readyState === 'complete';"));
  }

  protected Object runScript(String script, Object... arguments) {
    return ((JavascriptExecutor) driver).executeScript(script, arguments);
  }

  protected boolean pageContains(String text) {
    return driver.getPageSource().contains(text);
  }

  protected WebDriverWait waiting() {
    return new WebDriverWait(driver, TIMEOUT);
  }
}
