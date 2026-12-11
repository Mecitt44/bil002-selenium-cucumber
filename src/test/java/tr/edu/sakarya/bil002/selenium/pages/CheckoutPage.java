package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Ödeme akışı: bilgi formu (step-one), özet (step-two) ve onay (complete) adımları. */
public class CheckoutPage extends BasePage {

    private static final By AD = By.cssSelector("[data-test='firstName']");
    private static final By SOYAD = By.cssSelector("[data-test='lastName']");
    private static final By POSTA_KODU = By.cssSelector("[data-test='postalCode']");
    private static final By DEVAM_BUTONU = By.cssSelector("[data-test='continue']");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");
    private static final By ARA_TOPLAM = By.cssSelector("[data-test='subtotal-label']");
    private static final By VERGI = By.cssSelector("[data-test='tax-label']");
    private static final By TOPLAM = By.cssSelector("[data-test='total-label']");
    private static final By BITIR_BUTONU = By.cssSelector("[data-test='finish']");
    private static final By ONAY_BASLIGI = By.cssSelector("[data-test='complete-header']");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage bilgiAdimindaMi() {
        urlIcerirBekle("/checkout-step-one.html");
        gorunurBekle(AD);
        return this;
    }

    public void bilgileriDoldur(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
        tikla(DEVAM_BUTONU);
    }

    public String hataMesaji() {
        return metin(HATA_MESAJI);
    }

    public CheckoutPage ozetAdimindaMi() {
        urlIcerirBekle("/checkout-step-two.html");
        gorunurBekle(TOPLAM);
        return this;
    }

    public double araToplam() {
        return tutar(metin(ARA_TOPLAM));
    }

    public double vergi() {
        return tutar(metin(VERGI));
    }

    public double toplam() {
        return tutar(metin(TOPLAM));
    }

    public void siparisiTamamla() {
        tikla(BITIR_BUTONU);
        urlIcerirBekle("/checkout-complete.html");
    }

    public String onayMesaji() {
        return metin(ONAY_BASLIGI);
    }

    /** "Item total: $39.98" → 39.98 */
    private static double tutar(String etiket) {
        return Double.parseDouble(etiket.substring(etiket.indexOf('$') + 1).trim());
    }
}
