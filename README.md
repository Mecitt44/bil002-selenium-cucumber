# BIL002 – Selenium + Cucumber (Page Object Model)

**Ders:** BIL 002 Yazılım Doğrulama ve Sınama – Proje Kısım 2
**Öğrenci:** MAJD HASAN ALI ALI – 24010903105
**Test edilen site:** [SauceDemo (Swag Labs)](https://www.saucedemo.com)

SauceDemo e-ticaret sitesinin giriş, ürün listesi/sepet ve ödeme akışları için
Selenium WebDriver + Cucumber (BDD) ile yazılmış uçtan uca kabul testleri.

## Teknolojiler

| Araç | Sürüm |
|---|---|
| Java | 17 |
| Maven | 3.9+ |
| Selenium WebDriver | 4.25.0 (sürücü Selenium Manager ile otomatik indirilir) |
| Cucumber-JVM | 7.18.1 (`cucumber-junit-platform-engine`, `cucumber-picocontainer`) |
| JUnit | 5 (JUnit Platform Suite) |

## Çalıştırma

```bash
mvn test                        # Chrome penceresi açılarak
mvn test -Dheadless=true        # pencere açmadan (CI)
mvn test -Dbrowser=firefox      # Firefox ile
mvn test -Dcucumber.filter.tags=@smoke   # yalnızca @smoke senaryoları
```

Rapor: `target/cucumber-rapor/index.html` (HTML) ve `target/cucumber-rapor/cucumber.json`.
Başarısız senaryoların ekran görüntüsü rapora otomatik eklenir.

## Proje yapısı

```
src/test/java/tr/edu/sakarya/bil002/selenium/
├── RunCucumberTest.java          # JUnit 5 Suite – Cucumber motorunu çalıştırır
├── pages/                        # Page Object Model – tüm locator'lar burada
│   ├── BasePage.java             # WebDriverWait tabanlı ortak yardımcılar
│   ├── LoginPage.java
│   ├── InventoryPage.java
│   ├── CartPage.java
│   └── CheckoutPage.java
├── steps/                        # Step definitions – locator içermez
│   ├── GirisAdimlari.java
│   ├── UrunVeSepetAdimlari.java
│   ├── OdemeAdimlari.java
│   └── Hooks.java                # @After: ekran görüntüsü + tarayıcıyı kapatma
└── support/
    ├── DriverFactory.java        # chrome/firefox, headless seçimi
    └── TestBaglami.java          # senaryo başına WebDriver (PicoContainer DI)
src/test/resources/features/
├── giris.feature
├── urunler_ve_sepet.feature
└── odeme.feature
```

## Senaryolar (3 feature, 9 senaryo — 3 Scenario Outline — toplam 17 çalıştırma)

| Feature | Senaryo | Tür | Doğrulama |
|---|---|---|---|
| Giriş | Geçerli kullanıcı giriş yapar | Scenario | Başlık "Products" |
| Giriş | Geçersiz girişlerde hata mesajı (boş kullanıcı, boş şifre, yanlış şifre, kilitli kullanıcı) | **Scenario Outline** (4) | Hata metni birebir |
| Giriş | Menüden çıkış | Scenario | Giriş formu görünür |
| Sepet | Ürün ekle, sepette listele | Scenario | Rozet = 2, ürün adları |
| Sepet | Listeden ürün çıkar | Scenario | Rozet yok (0) |
| Sepet | Sepet sayfasından ürün çıkar | Scenario | Ürün listede yok, rozet = 1 |
| Sepet | Sıralama (A-Z, Z-A, fiyat artan/azalan) | **Scenario Outline** (4) | Liste sıralı + ilk ürün |
| Ödeme | Sipariş tamamlama | Scenario | Ara toplam 39.98, toplam = ara toplam + vergi, onay mesajı |
| Ödeme | Eksik teslimat bilgisi (ad, soyad, posta kodu) | **Scenario Outline** (3) | Hata metni birebir |

## Tasarım kuralları

- **Page Object Model:** Tüm `By` locator'ları `pages/` altındaki sınıflarda `private static final` alan olarak tutulur.
  Step definition sınıflarında hiç locator yoktur; adımlar yalnızca sayfa metotlarını çağırır.
- **Bekleme stratejisi:** Örtük bekleme kapalıdır (`implicitlyWait = 0`). Tüm beklemeler `BasePage` içindeki
  `WebDriverWait` + `ExpectedConditions` ile yapılır. `Thread.sleep` kullanılmaz.
- **Locator seçimi:** Kararlılık için SauceDemo'nun `data-test` öznitelikleri kullanıldı (`[data-test='login-button']`).
  Ürün butonları ürün adından türetilir (`Sauce Labs Backpack` → `add-to-cart-sauce-labs-backpack`).
- **Bağımsız senaryolar:** Her senaryo yeni bir tarayıcı açar (`TestBaglami`, PicoContainer); sepet durumu senaryolar
  arasında taşınmaz.
- **Her senaryoda en az bir doğrulama** (JUnit 5 `Assertions`).

## Sonuç

Yerel çalıştırma (headless Chromium): **17 test, 17 geçti, 0 hata** (~26 sn).
Doğrulamaların gerçekten hata yakaladığı, beklenen ara toplam kasıtlı olarak 39.99 yapılarak kontrol edildi:
senaryo `expected: <39.99> but was: <39.98>` ile kırmızıya döndü.

## Yapay zekâ kullanımı

Bu projenin kodu ve dokümantasyonu Claude (Anthropic) yapay zekâ asistanı desteğiyle hazırlanmıştır;
commit'lerde `Co-Authored-By` satırı ile belirtilmiştir.
