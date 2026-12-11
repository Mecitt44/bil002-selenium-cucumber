package tr.edu.sakarya.bil002.selenium.steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutPage;
import tr.edu.sakarya.bil002.selenium.support.TestBaglami;

/** Ödeme (checkout) adımları. */
public class OdemeAdimlari {

    private static final double DELTA = 0.001;

    private final TestBaglami baglam;

    public OdemeAdimlari(TestBaglami baglam) {
        this.baglam = baglam;
    }

    private CheckoutPage odeme() {
        return new CheckoutPage(baglam.getDriver());
    }

    @When("kullanıcı ödemeye geçer")
    public void odemeyeGecer() {
        new CartPage(baglam.getDriver()).yuklendiMi().odemeyeGec();
    }

    @When("ad {string}, soyad {string} ve posta kodu {string} girer")
    public void bilgileriGirer(String ad, String soyad, String postaKodu) {
        odeme().bilgileriDoldur(ad, soyad, postaKodu);
    }

    @Then("ödeme özetinde ara toplam {double} olmalıdır")
    public void araToplam(double beklenen) {
        assertEquals(beklenen, odeme().ozetAdimindaMi().araToplam(), DELTA);
    }

    @Then("toplam tutar ara toplam ile verginin toplamına eşit olmalıdır")
    public void toplamTutarDogru() {
        CheckoutPage sayfa = odeme().ozetAdimindaMi();
        assertEquals(sayfa.araToplam() + sayfa.vergi(), sayfa.toplam(), DELTA);
    }

    @When("kullanıcı siparişi tamamlar")
    public void siparisiTamamlar() {
        odeme().ozetAdimindaMi().siparisiTamamla();
    }

    @Then("{string} onay mesajı görünmelidir")
    public void onayMesaji(String beklenen) {
        assertEquals(beklenen, odeme().onayMesaji());
    }

    @Then("ödeme formunda {string} hatası görünmelidir")
    public void odemeHatasi(String beklenen) {
        assertEquals(beklenen, odeme().hataMesaji());
    }
}
