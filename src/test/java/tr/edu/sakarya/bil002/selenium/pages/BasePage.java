package tr.edu.sakarya.bil002.selenium.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfa sınıflarının ortak tabanı. Etkileşimler yalnızca açık beklemeler
 * ({@link WebDriverWait}) üzerinden yapılır; {@code Thread.sleep} kullanılmaz.
 */
public abstract class BasePage {

    public static final String TEMEL_URL = System.getProperty("baseUrl", "https://www.saucedemo.com");
    private static final Duration ZAMAN_ASIMI = Duration.ofSeconds(10);

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ZAMAN_ASIMI);
    }

    protected WebElement gorunurBekle(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tikla(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void yaz(By locator, String metin) {
        WebElement alan = gorunurBekle(locator);
        alan.clear();
        if (metin != null && !metin.isEmpty()) {
            alan.sendKeys(metin);
        }
    }

    protected String metin(By locator) {
        return gorunurBekle(locator).getText().trim();
    }

    protected List<WebElement> hepsiniBekle(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected boolean mevcutMu(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected void urlIcerirBekle(String parca) {
        wait.until(ExpectedConditions.urlContains(parca));
    }

    /** "Sauce Labs Backpack" → "sauce-labs-backpack" (SauceDemo'nun data-test kimlik biçimi). */
    protected static String kimlik(String urunAdi) {
        return urunAdi.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-").replaceAll("(^-|-$)", "");
    }
}
