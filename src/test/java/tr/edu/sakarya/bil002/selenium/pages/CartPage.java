package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/** Sepet sayfası (/cart.html). */
public class CartPage extends BasePage {

    private static final By BASLIK = By.cssSelector("[data-test='title']");
    private static final By URUN_ADLARI = By.cssSelector("[data-test='inventory-item-name']");
    private static final By CHECKOUT_BUTONU = By.cssSelector("[data-test='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public CartPage yuklendiMi() {
        urlIcerirBekle("/cart.html");
        gorunurBekle(BASLIK);
        return this;
    }

    public List<String> urunAdlari() {
        return driver.findElements(URUN_ADLARI).stream().map(WebElement::getText).toList();
    }

    public void sepettenCikar(String urunAdi) {
        By cikar = By.cssSelector("[data-test='remove-" + kimlik(urunAdi) + "']");
        tikla(cikar);
        wait.until(d -> d.findElements(cikar).isEmpty());
    }

    public CheckoutPage odemeyeGec() {
        tikla(CHECKOUT_BUTONU);
        return new CheckoutPage(driver).bilgiAdimindaMi();
    }
}
