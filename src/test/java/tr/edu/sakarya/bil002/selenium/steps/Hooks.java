package tr.edu.sakarya.bil002.selenium.steps;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import tr.edu.sakarya.bil002.selenium.support.TestBaglami;

/** Senaryo sonunda tarayıcıyı kapatır; başarısız senaryoya ekran görüntüsü ekler. */
public class Hooks {

    private final TestBaglami baglam;

    public Hooks(TestBaglami baglam) {
        this.baglam = baglam;
    }

    @After
    public void kapat(Scenario senaryo) {
        try {
            if (senaryo.isFailed() && baglam.driverVarMi()) {
                byte[] goruntu = ((TakesScreenshot) baglam.getDriver()).getScreenshotAs(OutputType.BYTES);
                senaryo.attach(goruntu, "image/png", senaryo.getName());
            }
        } finally {
            baglam.kapat();
        }
    }
}
