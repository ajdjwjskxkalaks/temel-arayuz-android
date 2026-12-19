# Kullanım Notları ve Hata Uyarıları

Bu dosya, üretilecek Android arayüz kodlarını AI (yapay zeka) olarak kullanırken
takılması gereken kuralları, önerileri ve hatalı kod üretimi risklerini içerir.

---

## 1. Bu arayüz tasarımı ne içindir?

- Her Android uygulamasında yeniden kullanılabilecek **temel bir arayüz şablonudur**.
- Renkler, boyutlar ve stiller tek dosyada (`colors.xml`, `dimens.xml`, `styles.xml`)
  merkezi olarak tanımlanmıştır. Yeni ekran açarken bu değerleri yeniden yazmak yerine
  referans almalısınız.
- `activity_main.xml` ana şablondur; `item_card.xml`, `view_empty_state.xml` ve
  `view_error_state.xml` ise her ekran için kopyalanıp uyarlanabilecek bileşenlerdir.

---

## 2. AI ile kod üretirken dikkat etmeniz gerekenler

### Renkler
- **Doğru:** `android:textColor="@color/color_text_primary"`
- **Hatalı / kaçınılacak:** `android:textColor="#0F172A"` veya kod içinde
  `Color.parseColor("#0F172A")` gibi hard-coded renkler.
- Yeni bir renk eklemek isterseniz mutlaka `colors.xml` dosyasına ekleyin,
  doğrudan layout içinde yazmayın.

### Boyutlar (dp / sp)
- **Doğru:** `android:layout_margin="@dimen/spacing_medium"`
- **Hatalı / kaçınılacak:** `android:layout_margin="16dp"`, `android:textSize="14sp"`
- Farklı ekran yoğunluklarında `px` birimi kullanmayın; her zaman `dp` (boyut) ve
  `sp` (yazı) kullanın. `dimens.xml` dosyasındaki tanımlamaları referans alın.

### Tema ve stiller
- Her Activity'nin `AndroidManifest.xml` içinde `android:theme="@style/AppTheme"`
  şeklinde tema tanımlandığından emin olun.
- Koyu tema (dark mode) eklenecekse `values-night/` klasörü açılıp
  `colors.xml` ve `styles.xml` dosyalarının dark versiyonları override edilmelidir.
- `AppTheme` NoActionBar kullanıyor; ekranlarda `ActionBar` yerine
  `MaterialToolbar` (AppBar) kullanın.

### Layout ve bileşenler
- `android:fitsSystemWindows="true"` CoordinatorLayout ve AppBar'da kalmalıdır;
  aksi halde status bar ile içerik çakışabilir.
- Fragment içeriği `app_content_frame` (FrameLayout) içinde değişir; bu id'nin
  değişmemesi gerekir.
- Uzun metinlerde mutlaka `android:maxLines` ve `android:ellipsize="end"` tanımlayın,
  aksi takdirde metin ekranın dışına taşabilir.
- `TextView` stillerinde `android:includeFontPadding="false"` kullanılmıştır;
  metinlerin altura ayarlarında farklılık olabilir, testi cihazda yapın.

### Menüler
- `bottom_nav_menu.xml` ve `main_top_actions.xml` içindeki ikon referansları
  (`@drawable/ic_home` gibi) gerçek drawable dosyaları ile eşleşmelidir.
  Referans edilen drawable yoksa uygulama çalışırken çökme (crash) verebilir.

### Çok dilli destek (i18n / l10n)
- Tüm arayüz metinleri `values/strings.xml` dosyasında anahtar-değer olarak
  tanımlanmıştır. Layout ve menü dosyalarında **asla doğrudan metin yazılmayacak**;
  her zaman `@string/anahtar` referansı kullanılmalıdır.
- **Doğru:** `android:text="@string/nav_home"`
- **Hatalı / kaçınılacak:** `android:text="Ana Sayfa"` (doğrudan Türkçe yazım)
- Yeni bir dil ekleneğinde `values-<dil_kodu>/` klasörü açılır ve aynı
  anahtarlarla ayrı bir `strings.xml` oluşturulur. Örn: `values-en/`
  (İngilizce), `values-de/` (Almanca), `values-ar/` (Arapça).
- Android, cihazın dil ayarına göre uygun `values-<dil>/` klasöründeki
  dosyayı otomatik seçer; kodda elle dil kontrolü yapmaya gerek yoktur.
- String anahtarları İngilizce, anlamlı ve türkçe karakter içermeyen
  isimlerle yazılmalıdır (örn. `nav_home`, `error_title`). Anahtarlar tüm
  dil dosyalarında aynı kalmalı, sadece değerler değişir.
- İçerik açıklamaları (`contentDescription`) de `@string/` ile çağrılmalıdır,
  aksi takdirde erişilebilirlik (accessibility) diğer dillerde bozulur.

---

## 3. AI tarafından üretilmesi engellenmesi gereken hatalı kod desenleri

Aşağıdaki desenler AI tarafından üretilirse **doğrudan reddedilmeli** ve
yukarıdaki doğru örneklerle değiştirilmelidir:

| # | Hatalı desen | Neden tehlikeli | Doğru uygulama |
|---|-------------|----------------|----------------|
| 1 | `android:textColor="#FFFFFF"` | Tema değişimi zorlaşır, tek bir yerden renk değiştirilemez | `@color/color_text_primary` |
| 2 | `android:layout_width="16dp"` hard-coded | Farklı ekranlarda bozulur, merkezi kontrol yok | `@dimen/spacing_medium` |
| 3 | `android:textSize="18sp"` hard-coded | Yazı büyüklüğü tek yerden yönetilemez | `@dimen/text_size_subtitle` |
| 4 | Kod içinde `Color.parseColor(...)` | Renk merkezi bozulur, dark mode desteklenmez | `ContextCompat.getColor(context, R.color.color_primary)` |
| 5 | `android:visibility="gone"` kalıcı olarak XML'de | Boş/hata durumları yönetilemez, kullanıcıya boş ekran görünür | Fragment/ViewModel ile programatik göster/gizle |
| 6 | Hata ekranında exception stack trace gösterimi | Güvenlik riski, kullanıcı korkar | Sadece Türkçe, anlaşılır kullanıcı mesajı |
| 7 | `android:layout_marginTop="?attr/actionBarSize"` unutulması | AppBar ile içerik çakışır | `activity_main.xml` FrameLayout'ta tanımlı |
| 8 | BottomNavigationView'de 5'den fazla sekme | Ekran daralıyor, kullanım zorlaşır | 3-5 sekmeyle sınırlı tutun |
| 9 | Layout'da doğrudan Türkçe metin (`android:text="Merhaba"`) | Çok dilli desteği engeller, her dilde metin tekrar edilmeli | `@string/anahtar` + `values-<dil>/strings.xml` |

---

## 4. Dosya ve klasör yapısı önerisi

```
app/src/main/res/
├── values/
│   ├── colors.xml      # Renk paleti (tek kaynak)
│   ├── dimens.xml      # Boyut ve aralık tanımlamaları
│   ├── strings.xml     # Varsayılan dil metinleri (Türkçe)
│   ├── styles.xml      # Tema ve bileşen stilleri
│   └── arrays.xml      # ListPreference seçenekleri (tema, dil vb.)
├── values-en/          # İngilizce metinleri (örnek yeni dil)
│   └── strings.xml     # İngilizce çevirileri
├── values-tr/          # Türkçe metinleri (isteğe bağlı ayrı dosya)
│   └── strings.xml
├── values-night/       # Karanlık tema renkleri (otomatik devreye girer)
│   └── colors.xml
├── values-sw600dp/     # Tablet / geniş ekran boyutları (otomatik devreye girer)
│   └── dimens.xml
├── layout/
│   ├── activity_main.xml          # Ana ekran şablonu (telefon)
│   ├── activity_auth.xml          # Giriş / kayıt ekranı (Özellik A - isteğe bağlı)
│   ├── activity_settings.xml      # Ayarlar ekranı (dark mode, dil vb.)
│   ├── fragment_detail.xml        # İçerik detay ekranı
│   ├── fragment_form.xml          # Veri girişi form ekranı
│   ├── fragment_search_results.xml# Arama sonuçları ekranı
│   ├── item_card.xml              # Temel liste kartı (simge + başlık + açıklama)
│   ├── item_card_image.xml        # Görseli liste kartı (büyük görsel + metin)
│   ├── item_card_switch.xml       # Ayar kartı (anahtar/değiştirge)
│   ├── view_empty_state.xml       # Boş durum ekranı
│   └── view_error_state.xml       # Hata durumu ekranı
├── layout-w600dp/                 # Tablet özel layout (otomatik devreye girer)
│   └── activity_main.xml          # Tablet ana ekran (geniş boyutlardan faydalanır)
├── menu/
│   ├── bottom_nav_menu.xml        # Alt navigasyon
│   └── main_top_actions.xml       # Üst çubuk eylemleri
├── navigation/
│   └── nav_graph.xml              # Ekranlar arası gezinme rotaları
├── mipmap-mdpi/                   # Launcher simgeleri (daha fazla klasör: hdpi, xhdpi, xxhdpi, xxxhdpi)
│   ├── ic_launcher.xml
│   └── ic_launcher_round.xml
├── drawable/
│   ├── ic_home.xml
│   ├── ic_search.xml
│   ├── ic_favorite.xml
│   ├── ic_person.xml
│   ├── ic_add.xml
│   ├── ic_chevron_right.xml
│   ├── ic_placeholder.xml
│   ├── ic_empty.xml
│   ├── ic_error.xml
│   └── splash_background.xml
app/src/main/java/com/example/temelarayuz/
├── MainActivity.kt          # Ana ekran + NavController
├── ThemeManager.kt          # Karanlık mod ve dil tercihi
├── SettingsActivity.kt      # Ayarlar ekranı
├── AuthActivity.kt          # Özellik A - Giriş/Kayıt (isteğe bağlı)
├── DetailFragment.kt        # İçerik detay fragment'i
├── FormFragment.kt          # Veri girişi form fragment'i
└── SearchResultsFragment.kt # Arama sonuçları fragment'i
```

---

## 5. Yeni bir ekran açarken kontrol listesi

- [ ] `colors.xml` içinde gerekli tüm renkler mevcut mu?
- [ ] `dimens.xml` içinde gerekli tüm boyutlar mevcut mu?
- [ ] `styles.xml` içinde uygun bir stil var mı (Body, Title, Secondary vb.)?
- [ ] Layout'da hard-coded renk (`#RRGGBB`) yok mu?
- [ ] Layout'da hard-coded dp/sp değeri yok mu?
- [ ] `android:maxLines` ve `android:ellipsize` uzun metinlerde tanımlı mı?
- [ ] Activity manifest'te `@style/AppTheme` ile tanımlanmış mı?
- [ ] Referans edilen drawable dosyaları var mı?
- [ ] `android:fitsSystemWindows="true"` CoordinatorLayout'da var mı?
- [ ] Hata / boş durum ekranı için uygun bileşen kullanıldı mı?
- [ ] Dark mode için values-night/colors.xml mevcut mu?
- [ ] Tüm string anahtarları tüm dil dosyalarında aynı mı?
- [ ] İsteğe bağlı özellikler (örn. Kimlik Doğrulama) güvenle çıkarılebilir mi?

---

## 7. Karanlık Mod (Dark Mode) ve Ayarlar Ekranı

### Karanlık mod nasıl çalışır?
- `values-night/colors.xml` dosyası, sistem koyu tema ayarı etkin olduğunda
  `values/colors.xml`'deki renkleri otomatik override eder.
- `AppTheme` zaten `Theme.MaterialComponents.DayNight.NoActionBar` üzerinden
  tanımlanmıştır, bu yüzden ekstra tema ayarı gerekmez.
- Ayarlardan "Karanlık Mod" seçeneği `SwitchPreferenceCompat` ile
  `pref_dark_mode` anahtarında saklanır; kodda bu değere göre
  `AppCompatDelegate.setDefaultNightMode()` çağrısı yapılarak tema
  değiştirilebilir.

### UYARI: Dark mode için sadece `values-night/colors.xml` yeterli değildir;
         kodda da SharedPreferences'tan okunan tercihe göre gece modu
         zorunlu kılabilir veya sistem ayarını takip edebilir.
         Bu mantık Activity'lerde (`onCreate` içinde) veya
         `Application` sınıfında yönetilmelidir.

---

## 9. Yeni Ekran Şablonları (Detay, Form, Arama)

### fragment_detail.xml — İçerik Detay Ekranı
- İçerik detayını gösterir: büyük görsel, başlık, açıklama, meta bilgiler (tarih, yazar)
- Altta "Kaydet" ve "Paylaş" eylem butonları bulunur
- Fragment olarak `app_content_frame` içinde gösterilir
- `nav_graph.xml` içinde `detailFragment` olarak tanımlanmıştır; `itemId` argümanı ile hangi içeriğin gösterileceği iletilir

### fragment_form.xml — Veri Girişi Form Ekranı
- TextInputLayout ile sarılmış giriş alanları (isim, e-posta vb.)
- Onay kutusu (şartları kabul etme) ve Gönder/İptal butonları
- Form gönderilmeden önce validasyon gerekli; boş zorunlu alanlar için `setError()` kullanılmalıdır

### fragment_search_results.xml — Arama Sonuçları Ekranı
- En üstte arama çubuğu, altında RecyclerView ile sonuç listesi
- Sonuç yoksa `view_empty_state.xml`, hata varsa `view_error_state.xml` dahil edilir (kodla görünür/gizli)
- `include` etiketi ile bu durum ekranları sabit olarak layout'a eklenmiştir; varsayılan `android:visibility="gone"`

### Kart Varyantları
| Dosya | Kullanım Alanı |
|---|---|
| `item_card.xml` | Temel liste (simge + başlık + kısa açıklama + yön işareti) |
| `item_card_image.xml` | Galeri / ürün / haber kartı (büyük görsel 3:4 oranında + metin) |
| `item_card_switch.xml` | Ayarlar ekranında anahtar/değiştirge satırı |

### UYARI: item_card_image.xml'de `app:layout_constraintDimensionRatio="3:4"` kullanılmıştır.
         Farklı oranlarda görseller kartı bozacaktır; görsel yüklerken bu oranı koruyun.

---

## 6. Navigation Graph (nav_graph.xml)

### Ne işe yarar?
- Tüm ekranlar arası gezinme rotalarını merkezi olarak tanımlar
- `app:startDestination` ile uygulama açıldığında ilk açılan ekran belirlenir
- DeepLink desteği ile dışarıdan gelen intent'lerle doğrudan ekrana yönlendirme yapılabilir

### UYARI: `android:name` içindeki sınıf adı projenizdeki gerçek Activity/Fragment sınıfıyla
         eşleşmeli. Aksi takdirde çalışma zamanında `ClassNotFoundException` alabilirsiniz.

### Özellik A (AuthActivity) çıkarılma notu:
         Eğer giriş/kayıt özelliği gerekmiyorsa, `nav_graph.xml` içindeki `authActivity`
         bloğu ve `AndroidManifest.xml`'deki AuthActivity kaydı birlikte silinmelidir.

---

## 7. Splash Ekranı (splash_background.xml)

### Nasıl ayarlanır?
- `styles.xml`'deki `AppTheme.Splash` stili, `android:windowBackground` olarak
  `@drawable/splash_background` kullanır
- Splash Activity'nin teması `AppTheme.Splash` olarak tanımlanmalıdır
- Uygulama başlangıcında sistem bu drawable'ı pencere arka planı olarak gösterir

### UYARI: `splash_background.xml` içinde referans edilen `@drawable/ic_placeholder`
         dosyası `drawable/` klasöründe bulunmalı, yoksa splash ekran görünmez.

---

## 8. Launcher Simgeleri (mipmap/)

### Ne işe yarar?
- `AndroidManifest.xml`'de `android:icon="@mipmap/ic_launcher"` ve
  `android:roundIcon="@mipmap/ic_launcher_round"` referansları kullanılmıştır.
- Bu dosyalar `mipmap-mdpi`, `mipmap-hdpi`, `mipmap-xhdpi`, `mipmap-xxhdpi`,
  `mipmap-xxxhdpi` klasörlerinde vektör drawable olarak tanımlanmıştır.
- Farklı ekran yoğunluklarında uygun boyutta simge gösterilmesini sağlar.

### UYARI: Eğer bu dosyalardan herhangi biri eksikse, Gradle kaynak bağlama
         (resource linking) aşamasında hata alırsınız. Tüm klasörlerde
         `ic_launcher.xml` ve `ic_launcher_round.xml` dosyalarının olması
         zorunludur.

---

## 9. ÖZELLİK A — Kimlik Doğrulama (Giriş / Kayıt Ol) — İsteğe Bağlı Modül

### Neden var?
Her uygulamada kayıt ol / giriş yap seçeneği bulunmaz. Bu yüzden kimlik
doğrulama ekranları (AuthActivity, activity_auth.xml) **İSTEĞE BAĞLI**
tasarımlandı. Temel şablonu kopyalayıp yeni bir proje oluşturduğunuzda
iki yolunuz vardır:

#### Yol 1: Özellik A gerekiyorsa (giriş/kayıt var)
- `activity_auth.xml` ve ilgili `AuthActivity` dosyasını projeye dahil edin.
- `AndroidManifest.xml` içinde `<activity android:name=".AuthActivity">`
  kaydını ekleyin.
- `activity_main.xml`'de giriş yapma butonu veya intent ekleyin.

#### Yol 2: Özellik A gerekmıyorsa (giriş/kayıt yok)
- `activity_auth.xml` dosyasını SILIN.
- `AuthActivity` sınıf dosyasını (java/kotlin) SILIN.
- `AndroidManifest.xml` içinde AuthActivity kaydını SILIN.
- **Diğer hiçbir dosyada değişiklik yapmana gerek yoktur.** activity_main.xml,
  item_card.xml, colors.xml gibi dosyalar kimlik doğrulama ile bağımsızdır,
  onları çıkarmak projeyi bozmaz.

### UYARI: activity_auth.xml'i silerken AndroidManifest.xml'deki
         AuthActivity kaydını unutursanız derleme hatası alırsınız.
         İki işlemi aynı anda yapın.

### AI'a not: Özellik A ile ilgili kodları çıkarırken
         - Sadece `activity_auth.xml` ve `AuthActivity` dosyalarına odaklanın.
         - `activity_main.xml` içinde AuthActivity'ye doğrudan referans
           varsa (startActivity, intent vb.) onu da kaldırın.
         - Diğer layout, renk, boyut ve stil dosyalarına dokunmayın;
           onlar kimlik doğrulama ile ilişkili değildir.

---

## 10. Son not

Bu dosya AI olarak sizinle birlikte çalışırken size rehberlik etmek içindir.
Herhangi bir kod parçası bu kurallarla çeliştiği gözlenirse, AI'dan düzeltilmesini
istemeli ve yukarıdaki tabloya göre hatalı desenleri düzeltmelisiniz.

İyi çalışmalar dileriz.