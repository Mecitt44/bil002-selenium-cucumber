package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.support.TestBaglami;

/** Ürün listesi, sıralama ve sepet adımları. */
public class UrunVeSepetAdimlari {

    private final TestBaglami baglam;

    public UrunVeSepetAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private InventoryPage urunler() {
        return new InventoryPage(baglam.getDriver());
    }

    @Given("sepete {string} ürünü eklenmiştir")
    @When("kullanıcı {string} ürününü sepete ekler")
    public void sepeteEkler(String urunAdi) {
        urunler().sepeteEkle(urunAdi);
    }

    @When("kullanıcı ürün listesinden {string} ürününü sepetten çıkarır")
    public void listedenCikarir(String urunAdi) {
        urunler().sepettenCikar(urunAdi);
    }

    @Then("sepet rozetinde {int} görünmelidir")
    public void sepetRozeti(int beklenen) {
        assertEquals(beklenen, urunler().sepetteKacUrunVar());
    }

    @When("kullanıcı sepete gider")
    public void sepeteGider() {
        urunler().sepeteGit();
    }

    @Then("sepette {string} ürünü listelenmelidir")
    public void sepetteListelenmeli(String urunAdi) {
        List<String> adlar = new CartPage(baglam.getDriver()).yuklendiMi().urunAdlari();
        assertTrue(adlar.contains(urunAdi), "Sepette beklenen ürün yok: " + adlar);
    }

    @When("kullanıcı sepet sayfasında {string} ürününü çıkarır")
    public void sepetSayfasindaCikarir(String urunAdi) {
        new CartPage(baglam.getDriver()).yuklendiMi().sepettenCikar(urunAdi);
    }

    @Then("sepette {string} ürünü listelenmemelidir")
    public void sepetteListelenmemeli(String urunAdi) {
        List<String> adlar = new CartPage(baglam.getDriver()).urunAdlari();
        assertFalse(adlar.contains(urunAdi), "Ürün sepetten çıkmadı: " + adlar);
    }

    @When("kullanıcı ürünleri {string} seçeneğiyle sıralar")
    public void siralar(String secenek) {
        urunler().siralamaSec(secenek);
    }

    @Then("ürünler {string} göre {string} sıralı olmalıdır")
    public void siraliOlmali(String alan, String yon) {
        boolean artan = "artan".equals(yon);
        if ("ada".equals(alan)) {
            List<String> gercek = urunler().urunAdlari();
            List<String> beklenen = new ArrayList<>(gercek);
            Comparator<String> karsilastirici = Comparator.naturalOrder();
            beklenen.sort(artan ? karsilastirici : karsilastirici.reversed());
            assertEquals(beklenen, gercek);
        } else {
            List<Double> gercek = urunler().urunFiyatlari();
            List<Double> beklenen = new ArrayList<>(gercek);
            Comparator<Double> karsilastirici = Comparator.naturalOrder();
            beklenen.sort(artan ? karsilastirici : karsilastirici.reversed());
            assertEquals(beklenen, gercek);
        }
    }

    @Then("ilk ürün {string} olmalıdır")
    public void ilkUrun(String beklenen) {
        assertEquals(beklenen, urunler().urunAdlari().get(0));
    }
}
