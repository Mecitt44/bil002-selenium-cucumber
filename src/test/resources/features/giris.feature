@giris
Feature: Kullanıcı girişi
  Bir SauceDemo müşterisi olarak
  hesabıma güvenli şekilde giriş ve çıkış yapabilmek istiyorum
  böylece ürünleri görüntüleyip alışveriş yapabilirim.

  Background:
    Given kullanıcı giriş sayfasını açar

  @smoke
  Scenario: Geçerli kullanıcı başarıyla giriş yapar
    When kullanıcı adı "standard_user" ve şifre "secret_sauce" ile giriş yapar
    Then ürünler sayfası "Products" başlığıyla açılmalıdır

  Scenario Outline: Geçersiz girişlerde uygun hata mesajı gösterilir
    When kullanıcı adı "<kullanici>" ve şifre "<sifre>" ile giriş yapar
    Then "<mesaj>" hata mesajı görünmelidir

    Examples:
      | kullanici       | sifre        | mesaj                                                                     |
      |                 | secret_sauce | Epic sadface: Username is required                                        |
      | standard_user   |              | Epic sadface: Password is required                                        |
      | standard_user   | yanlis_sifre | Epic sadface: Username and password do not match any user in this service |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |

  Scenario: Giriş yapan kullanıcı menüden çıkış yapar
    When kullanıcı adı "standard_user" ve şifre "secret_sauce" ile giriş yapar
    And kullanıcı menüden çıkış yapar
    Then giriş formu tekrar görünmelidir
