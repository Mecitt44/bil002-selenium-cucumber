package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;
import tr.edu.sakarya.bil002.selenium.support.TestBaglami;

/** Giriş / çıkış adımları. Locator içermez; tüm etkileşim sayfa sınıflarındadır. */
public class GirisAdimlari {

    private final TestBaglami baglam;

    public GirisAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private LoginPage girisSayfasi() {
        return new LoginPage(baglam.getDriver());
    }

    @Given("kullanıcı giriş sayfasını açar")
    public void girisSayfasiniAcar() {
        girisSayfasi().ac();
    }

    @When("kullanıcı adı {string} ve şifre {string} ile giriş yapar")
    public void girisYapar(String kullaniciAdi, String sifre) {
        girisSayfasi().girisYap(kullaniciAdi, sifre);
    }

    @Given("{string} kullanıcısı ile giriş yapılmıştır")
    public void girisYapilmistir(String kullaniciAdi) {
        girisSayfasi().ac().girisYap(kullaniciAdi, "secret_sauce");
        new InventoryPage(baglam.getDriver()).yuklendiMi();
    }

    @Then("ürünler sayfası {string} başlığıyla açılmalıdır")
    public void urunlerSayfasiAcilmali(String beklenenBaslik) {
        assertEquals(beklenenBaslik, new InventoryPage(baglam.getDriver()).yuklendiMi().baslik());
    }

    @Then("{string} hata mesajı görünmelidir")
    public void hataMesajiGorunmeli(String beklenenMesaj) {
        assertEquals(beklenenMesaj, girisSayfasi().hataMesaji());
    }

    @When("kullanıcı menüden çıkış yapar")
    public void cikisYapar() {
        new InventoryPage(baglam.getDriver()).cikisYap();
    }

    @Then("giriş formu tekrar görünmelidir")
    public void girisFormuGorunmeli() {
        assertTrue(girisSayfasi().girisFormuGorunurMu(), "Çıkıştan sonra giriş formu görünmeli");
    }
}
