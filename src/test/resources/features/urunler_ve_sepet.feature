@sepet
Feature: Ürün listesi ve alışveriş sepeti
  Giriş yapmış bir müşteri olarak
  ürünleri sıralayıp sepetime ekleyip çıkarabilmek istiyorum
  böylece satın alacağım ürünleri yönetebilirim.

  Background:
    Given "standard_user" kullanıcısı ile giriş yapılmıştır

  @smoke
  Scenario: Ürün sepete eklenir ve sepette listelenir
    When kullanıcı "Sauce Labs Backpack" ürününü sepete ekler
    And kullanıcı "Sauce Labs Bike Light" ürününü sepete ekler
    Then sepet rozetinde 2 görünmelidir
    When kullanıcı sepete gider
    Then sepette "Sauce Labs Backpack" ürünü listelenmelidir
    And sepette "Sauce Labs Bike Light" ürünü listelenmelidir

  Scenario: Ürün listeden sepetten çıkarılır
    Given sepete "Sauce Labs Bolt T-Shirt" ürünü eklenmiştir
    When kullanıcı ürün listesinden "Sauce Labs Bolt T-Shirt" ürününü sepetten çıkarır
    Then sepet rozetinde 0 görünmelidir

  Scenario: Ürün sepet sayfasından çıkarılır
    Given sepete "Sauce Labs Backpack" ürünü eklenmiştir
    And sepete "Sauce Labs Onesie" ürünü eklenmiştir
    When kullanıcı sepete gider
    And kullanıcı sepet sayfasında "Sauce Labs Onesie" ürününü çıkarır
    Then sepette "Sauce Labs Onesie" ürünü listelenmemelidir
    And sepette "Sauce Labs Backpack" ürünü listelenmelidir
    And sepet rozetinde 1 görünmelidir

  Scenario Outline: Ürünler seçilen kritere göre sıralanır
    When kullanıcı ürünleri "<secenek>" seçeneğiyle sıralar
    Then ürünler "<alan>" göre "<yon>" sıralı olmalıdır
    And ilk ürün "<ilk_urun>" olmalıdır

    Examples:
      | secenek             | alan  | yon    | ilk_urun                          |
      | Name (A to Z)       | ada   | artan  | Sauce Labs Backpack               |
      | Name (Z to A)       | ada   | azalan | Test.allTheThings() T-Shirt (Red) |
      | Price (low to high) | fiyat | artan  | Sauce Labs Onesie                 |
      | Price (high to low) | fiyat | azalan | Sauce Labs Fleece Jacket          |
