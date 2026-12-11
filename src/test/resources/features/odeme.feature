@odeme
Feature: Ödeme ve sipariş
  Sepetinde ürün olan bir müşteri olarak
  teslimat bilgilerimi girip siparişimi tamamlayabilmek istiyorum.

  Background:
    Given "standard_user" kullanıcısı ile giriş yapılmıştır
    And sepete "Sauce Labs Backpack" ürünü eklenmiştir
    And sepete "Sauce Labs Bike Light" ürünü eklenmiştir
    When kullanıcı sepete gider
    And kullanıcı ödemeye geçer

  @smoke
  Scenario: Geçerli bilgilerle sipariş tamamlanır
    When ad "Majd", soyad "Ali" ve posta kodu "54050" girer
    Then ödeme özetinde ara toplam 39.98 olmalıdır
    And toplam tutar ara toplam ile verginin toplamına eşit olmalıdır
    When kullanıcı siparişi tamamlar
    Then "Thank you for your order!" onay mesajı görünmelidir

  Scenario Outline: Eksik teslimat bilgisinde ödeme ilerlemez
    When ad "<ad>", soyad "<soyad>" ve posta kodu "<posta>" girer
    Then ödeme formunda "<hata>" hatası görünmelidir

    Examples:
      | ad   | soyad | posta | hata                           |
      |      | Ali   | 54050 | Error: First Name is required  |
      | Majd |       | 54050 | Error: Last Name is required   |
      | Majd | Ali   |       | Error: Postal Code is required |
