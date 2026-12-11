package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

/** Ürün listesi sayfası (/inventory.html) ve üst menü. */
public class InventoryPage extends BasePage {

    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private static final By URUN_ADLARI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By URUN_FIYATLARI = By.cssSelector("[data-test='inventory-item-price']");
    private static final By SIRALAMA = By.cssSelector("[data-test='product-sort-container']");
    private static final By SEPET_ROZETI = By.cssSelector("[data-test='shopping-cart-badge']");
    private static final By SEPET_LINKI = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By MENU_BUTONU = By.id("react-burger-menu-btn");
    private static final By CIKIS_LINKI = By.cssSelector("[data-test='logout-sidebar-link']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public InventoryPage yuklendiMi() {
        urlIcerirBekle("/inventory.html");
        gorunurBekle(BASLIK);
        return this;
    }

    public String baslik() {
        return metin(BASLIK);
    }

    public List<String> urunAdlari() {
        return hepsiniBekle(URUN_ADLARI).stream().map(WebElement::getText).toList();
    }

    public List<Double> urunFiyatlari() {
        return hepsiniBekle(URUN_FIYATLARI).stream()
                .map(e -> Double.parseDouble(e.getText().replace("$", "").trim()))
                .toList();
    }

    public void sepeteEkle(String urunAdi) {
        tikla(By.cssSelector("[data-test='add-to-cart-" + kimlik(urunAdi) + "']"));
        gorunurBekle(By.cssSelector("[data-test='remove-" + kimlik(urunAdi) + "']"));
    }

    public void sepettenCikar(String urunAdi) {
        tikla(By.cssSelector("[data-test='remove-" + kimlik(urunAdi) + "']"));
        gorunurBekle(By.cssSelector("[data-test='add-to-cart-" + kimlik(urunAdi) + "']"));
    }

    /** Sepet rozetindeki sayı; rozet yoksa 0. */
    public int sepetteKacUrunVar() {
        if (!mevcutMu(SEPET_ROZETI)) {
            return 0;
        }
        return Integer.parseInt(metin(SEPET_ROZETI));
    }

    public void siralamaSec(String gorunenMetin) {
        new Select(gorunurBekle(SIRALAMA)).selectByVisibleText(gorunenMetin);
    }

    public CartPage sepeteGit() {
        tikla(SEPET_LINKI);
        return new CartPage(driver).yuklendiMi();
    }

    public LoginPage cikisYap() {
        tikla(MENU_BUTONU);
        wait.until(ExpectedConditions.elementToBeClickable(CIKIS_LINKI)).click();
        urlIcerirBekle(TEMEL_URL.replaceFirst("^https?://", ""));
        return new LoginPage(driver);
    }
}
