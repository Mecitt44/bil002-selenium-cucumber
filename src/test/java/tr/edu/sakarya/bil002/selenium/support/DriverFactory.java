package tr.edu.sakarya.bil002.selenium.support;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Tarayıcıyı sistem özelliklerine göre oluşturur.
 * <ul>
 *   <li>{@code -Dbrowser=chrome|firefox} (varsayılan chrome)</li>
 *   <li>{@code -Dheadless=true} pencere açmadan çalıştırır (CI için)</li>
 *   <li>{@code -Dchrome.binary=/yol/chrome} isteğe bağlı Chrome/Chromium yolu</li>
 * </ul>
 * Sürücü (chromedriver/geckodriver) Selenium Manager tarafından otomatik indirilir.
 */
public final class DriverFactory {

    private DriverFactory() {
    }

    public static WebDriver olustur() {
        String tarayici = System.getProperty("browser", "chrome").trim().toLowerCase();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));

        WebDriver driver;
        if ("firefox".equals(tarayici)) {
            FirefoxOptions secenekler = new FirefoxOptions();
            if (headless) {
                secenekler.addArguments("-headless");
            }
            driver = new FirefoxDriver(secenekler);
        } else {
            ChromeOptions secenekler = new ChromeOptions();
            if (headless) {
                secenekler.addArguments("--headless=new");
            }
            secenekler.addArguments("--window-size=1366,900", "--no-sandbox", "--disable-dev-shm-usage",
                    "--disable-search-engine-choice-screen", "--guest");
            String binary = System.getProperty("chrome.binary", "");
            if (!binary.isBlank()) {
                secenekler.setBinary(binary);
            }
            driver = new ChromeDriver(secenekler);
        }
        // Örtük bekleme kapalı: tüm beklemeler sayfa sınıflarındaki WebDriverWait ile yapılır.
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        return driver;
    }
}
