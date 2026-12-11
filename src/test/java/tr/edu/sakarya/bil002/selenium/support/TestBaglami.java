package tr.edu.sakarya.bil002.selenium.support;

import org.openqa.selenium.WebDriver;

/**
 * Senaryo boyunca adım sınıfları arasında paylaşılan nesne (PicoContainer ile enjekte edilir).
 * Her senaryo için yeni bir örnek oluşturulur.
 */
public class TestBaglami {

    private WebDriver driver;

    public WebDriver getDriver() {
        if (driver == null) {
            driver = DriverFactory.olustur();
        }
        return driver;
    }

    public boolean driverVarMi() {
        return driver != null;
    }

    public void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
