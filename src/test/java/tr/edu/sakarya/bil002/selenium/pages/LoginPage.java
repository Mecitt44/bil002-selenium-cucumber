package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Giriş sayfası (https://www.saucedemo.com/). */
public class LoginPage extends BasePage {

    private static final By KULLANICI_ADI = By.cssSelector("[data-test='username']");
    private static final By SIFRE = By.cssSelector("[data-test='password']");
    private static final By GIRIS_BUTONU = By.cssSelector("[data-test='login-button']");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage ac() {
        driver.get(TEMEL_URL + "/");
        gorunurBekle(GIRIS_BUTONU);
        return this;
    }

    public void girisYap(String kullaniciAdi, String sifre) {
        yaz(KULLANICI_ADI, kullaniciAdi);
        yaz(SIFRE, sifre);
        tikla(GIRIS_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }

    public boolean girisFormuGorunurMu() {
        return gorunurBekle(GIRIS_BUTONU).isDisplayed();
    }
}
