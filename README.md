# 🔄 Unit & Currency Converter - Aplikasi Android

## 📱 Deskripsi Aplikasi

Aplikasi Android modern untuk konversi mata uang real-time dan berbagai satuan fisika/teknis. Fitur unggulan:

- **Currency Converter**: 30+ mata uang dengan sinkronisasi real-time dari API
- **Unit Converter**: Panjang, berat, suhu, luas, tekanan, energi, kecepatan, gaya, penyimpanan digital
- **Offline Mode**: Caching otomatis ke Room Database
- **Dark/Light Mode**: Tema dinamis sesuai sistem Android
- **Material Design 3**: UI modern dengan warna primary (indigo), secondary (cyan), tertiary (pink)

---

## ✨ Fitur Utama

### 1. **Currency Converter**

- Konversi mata uang real-time dengan 30+ currency
- API gratis: exchangerate-api.com
- Offline mode: data cached secara otomatis
- Live conversion (tanpa tombol, nilai berubah real-time)
- Copy hasil dengan satu klik

### 2. **Basic Units Conversion**

- **Panjang**: Meter, Kilometer, Centimeter, Millimeter, Mile, Yard, Foot, Inch
- **Berat**: Kilogram, Gram, Milligram, Pound, Ounce, Ton
- **Suhu**: Celsius, Fahrenheit, Kelvin
- **Luas**: Square Meter, km², cm², Mile², Yard², Foot², Hectare, Acre

### 3. **Science Units Conversion**

- **Pressure**: Pascal, Kilopascal, Bar, Atmosphere, PSI, mmHg
- **Energy**: Joule, Kilojoule, Calorie, Kilocalorie, Watt-hour, kWh, Electron Volt
- **Speed**: m/s, km/h, mph, ft/s, Knot
- **Force**: Newton, Kilonewton, Pound-force, Dyne

### 4. **Digital Storage Conversion**

- Byte, KB, MB, GB, TB, PB
- Bit, Kilobit, Megabit, Gigabit

### 5. **Dark/Light Mode**

- Otomatis mengikuti sistem preference
- Tema indah dengan warna primary (indigo), secondary (cyan), tertiary (pink)

---

## 🛠️ Tech Stack

| Komponen             | Teknologi                                |
| -------------------- | ---------------------------------------- |
| **Language**         | Kotlin (Java 17)                         |
| **Build System**     | Gradle 8.x                               |
| **Compile SDK**      | API 34 (Android 14)                      |
| **Min SDK**          | API 24 (Android 7.0)                     |
| **Target SDK**       | API 34 (Android 14)                      |
| **Architecture**     | MVVM + Repository Pattern                |
| **UI Framework**     | ViewBinding + Jetpack Compose (optional) |
| **Material Design**  | Material Design 3 (v1.12.0)              |
| **Networking**       | Retrofit 2.9.0 + OkHttp 4.11.0           |
| **Serialization**    | Gson 2.10.1                              |
| **Database**         | Room 2.6.1                               |
| **State Management** | ViewModel + LiveData + Flow              |
| **Async**            | Kotlin Coroutines 1.7.3                  |
| **Local Storage**    | DataStore Preferences 1.0.0              |
| **Navigation**       | Navigation Component 2.7.5               |
| **Testing**          | JUnit 4 + Espresso                       |

---

## 📦 Struktur Project

```
Converter/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/yourapp/converter/
│   │   │   │   ├── MainActivity.kt                 # Activity utama dengan navigation
│   │   │   │   ├── ConverterApplication.kt        # Application class & DI setup
│   │   │   │   ├── data/
│   │   │   │   │   ├── api/
│   │   │   │   │   │   └── CurrencyApiService.kt  # Retrofit API service
│   │   │   │   │   ├── db/
│   │   │   │   │   │   └── Database.kt            # Room database setup
│   │   │   │   │   ├── model/
│   │   │   │   │   │   └── Models.kt              # Data classes
│   │   │   │   │   └── repository/
│   │   │   │   │       └── CurrencyRepository.kt  # Data layer abstraction
│   │   │   │   ├── ui/
│   │   │   │   │   ├── fragments/
│   │   │   │   │   │   ├── CurrencyFragment.kt    # Currency converter UI
│   │   │   │   │   │   ├── BaseUnitsFragment.kt   # Basic units converter
│   │   │   │   │   │   ├── ScienceFragment.kt     # Science units converter
│   │   │   │   │   │   ├── DigitalFragment.kt     # Digital storage converter
│   │   │   │   │   │   └── AboutFragment.kt       # About screen
│   │   │   │   │   ├── adapters/
│   │   │   │   │   │   └── UnitResultAdapter.kt   # Unit result list adapter
│   │   │   │   │   └── viewmodels/
│   │   │   │   │       ├── CurrencyViewModel.kt   # Currency conversion logic
│   │   │   │   │       ├── UnitConversionViewModel.kt  # Unit conversion logic
│   │   │   │   │       └── ViewModelFactory.kt    # ViewModel factory
│   │   │   │   └── utils/
│   │   │   │       └── UnitConversionHelper.kt    # Conversion calculations
│   │   │   ├── res/
│   │   │   │   ├── layout/
│   │   │   │   │   ├── activity_main.xml
│   │   │   │   │   ├── fragment_*.xml (4 fragments)
│   │   │   │   │   ├── item_*.xml (adapter items)
│   │   │   │   │   └── fragment_about.xml
│   │   │   │   ├── drawable/ (Material Design icons)
│   │   │   │   ├── values/
│   │   │   │   │   ├── colors.xml (light theme)
│   │   │   │   │   ├── themes.xml
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   └── dimens.xml
│   │   │   │   ├── values-night/
│   │   │   │   │   ├── colors.xml (dark theme)
│   │   │   │   │   └── themes.xml
│   │   │   │   ├── navigation/nav_graph.xml (Navigation component)
│   │   │   │   ├── menu/bottom_menu.xml
│   │   │   │   └── xml/
│   │   │   │       ├── backup_rules.xml
│   │   │   │       └── data_extraction_rules.xml
│   │   │   └── AndroidManifest.xml
│   │   ├── test/ (unit tests)
│   │   └── androidTest/ (instrumentation tests)
│   ├── build.gradle
│   └── proguard-rules.pro
├── build.gradle (root)
├── settings.gradle
├── gradle.properties
├── gradle/wrapper/
├── gradlew
├── gradlew.bat
└── .github/
```

### Permissions (AndroidManifest.xml)

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />
```

---

## 🚀 Setup & Installation

### Prasyarat

- **Android Studio**: Giraffe 2022.3 atau lebih baru
- **JDK**: 17+
- **Gradle**: 8.x (otomatis terdownload)
- **Android SDK**:
  - Min SDK: API 24 (Android 7.0)
  - Target SDK: API 34 (Android 14)
- **RAM**: Min 8GB direkomendasikan
- **Disk Space**: Min 5GB untuk Android Studio + SDKs

### Step-by-Step Installation

#### 1. Clone/Extract dan Buka Project

```bash
# Jika dari ZIP file, extract ke folder yang diinginkan
# Buka Android Studio → File → Open → pilih folder project
```

#### 2. Configure Java Version

Pastikan Android Studio menggunakan JDK 17:

- **File** → **Project Structure** → **JDK location**
- Pilih JDK 17+ (atau biarkan Android Studio mendeteksi otomatis)

#### 3. Sync Gradle Dependencies

```bash
# Android Studio akan otomatis melakukan sync
# Tunggu hingga:
# - Gradle build selesai
# - Dependencies terunduh
# - Indexing selesai (lihat status bar bawah)

# Jika ada error, jalankan:
./gradlew clean
./gradlew build
```

#### 4. Build Project

```bash
# Via Android Studio:
# Build → Make Project (Ctrl+F9)

# Atau via terminal:
./gradlew assembleDebug
```

#### 5. Setup Emulator (Rekomendasi)

```bash
# Buka Android Studio → Tools → Device Manager
# Create Virtual Device (Pixel 5, API 34 atau lebih)
# Launch emulator
```

Atau gunakan physical device dengan USB debugging enabled.

#### 6. Run Aplikasi

```bash
# Via Android Studio:
# - Pilih device/emulator dari dropdown
# - Klik tombol Run (Shift + F10)

# Atau via terminal:
./gradlew installDebug
```

**Expected Result**: Aplikasi terbuka dengan 5 tab navigation (Currency, Units, Science, Digital, Favorites)

---

## 📝 Panduan Penggunaan

### 🔗 Tab 1: Currency (Konversi Mata Uang)

**Fitur:**

- Real-time conversion dari 30+ mata uang
- Live update tanpa tombol convert
- Offline support dengan data tersimpan
- Copy hasil ke clipboard
- Save ke favorites

**Cara Pakai:**

1. Pilih **From** (mata uang asal) dari dropdown
2. Pilih **To** (mata uang tujuan) dari dropdown
3. Ketik **Amount** (jumlah uang)
4. Hasil konversi ditampilkan otomatis
5. Klik **Copy** untuk copy nilai hasil
6. Klik **Add to Favorites** untuk simpan konversi ini

**Offline Mode:**

- **Pertama kali**: Aplikasi fetch data dari ExchangeRate API
- **Setelah itu**: Data ter-cache ke Room Database
- **Tanpa internet**: Aplikasi gunakan data cached terakhir
- **Rate update**: Otomatis update saat tersedia koneksi internet

### 📏 Tab 2: Basic Units (Konversi Satuan Dasar)

**Kategori Tersedia:**

- **Length**: m, km, cm, mm, mile, yard, foot, inch
- **Weight**: kg, g, mg, lb, oz, ton
- **Temperature**: °C, °F, K
- **Area**: m², km², cm², mi², yd², ft², hectare, acre

**Cara Pakai:**

1. Pilih **Category** (panjang, berat, suhu, luas)
2. Pilih **Input Unit** (satuan sumber)
3. Ketik **value** di input field
4. Lihat **hasil semua satuan** di list bawah (otomatis dihitung)
5. Klik **Copy** di setiap item untuk copy nilai individual

### 🧪 Tab 3: Science (Konversi Satuan Sains & Teknik)

**Kategori Tersedia:**

- **Pressure**: Pa, kPa, bar, atm, PSI, mmHg
- **Energy**: J, kJ, cal, kcal, Wh, kWh, eV
- **Speed**: m/s, km/h, mph, ft/s, knot
- **Force**: N, kN, lbf, dyne

**Cara Pakai:**

1. Pilih **Type** (pressure, energy, speed, force)
2. Pilih **Input Unit** dari dropdown
3. Ketik **nilai**
4. Hasil semua satuan di kategori ditampilkan otomatis
5. Copy hasil sesuai kebutuhan

### 💾 Tab 4: Digital Storage (Konversi Satuan Digital)

**Satuan Tersedia:**

- **Byte-based**: Byte, KB, MB, GB, TB, PB
- **Bit-based**: Bit, Kilobit, Megabit, Gigabit

**Cara Pakai:**

1. Pilih **Input Unit** (Byte, KB, MB, GB, TB, PB, Bit, dll)
2. Ketik **jumlah**
3. Lihat konversi ke semua satuan digital lainnya
4. Copy nilai yang diperlukan

---

## 🔧 Troubleshooting & FAQ

### **❌ Gradle Sync Error**

**Gejala**: `Gradle sync failed` atau dependency error saat buka project

**Solusi:**
```bash
# 1. Invalidate caches:
File → Invalidate Caches → Restart

# 2. Clean Gradle cache:
./gradlew clean

# 3. Re-sync:
./gradlew build

# 4. Jika masih error, hapus .gradle folder:
rm -rf .gradle
./gradlew build
```

**Penyebab umum:**
- JDK version tidak kompatibel (perlu JDK 17+)
- Gradle wrapper corrupted
- Maven repository timeout

---

### **❌ Device/Emulator Tidak Terdeteksi**

**Gejala**: Dropdown device kosong atau device tidak muncul

**Solusi:**
1. **Emulator:**
   - Android Studio → Tools → Device Manager → Create Virtual Device
   - Atau jalankan existing emulator terlebih dahulu

2. **Physical Device:**
   - Enable USB Debugging: Settings → Developer Options → USB Debugging
   - Hubungkan dengan cable USB berkualitas
   - Verifikasi di terminal: `adb devices`

3. **Restart ADB:**
   ```bash
   adb kill-server
   adb start-server
   ```

---

### **❌ API Currency Error (Rate Limit / 429)**

**Gejala**: Currency tab menampilkan error, tidak bisa konversi

**Solusi:**
1. **Tunggu beberapa menit** (API gratis limit 1500 req/bulan)
2. **Gunakan offline data** (data cached dari request sebelumnya)
3. **Dapatkan API key gratis** di https://www.exchangerate-api.com

**Untuk menambah API key:**
- Buka `CurrencyApiService.kt`
- Tambahkan parameter `apikey` ke request URL

---

### **❌ App Crash saat Startup**

**Gejala**: App force close/crash langsung saat dibuka

**Debug:**
1. Buka **Logcat** di Android Studio (View → Tool Windows → Logcat)
2. Cari **Error/Exception** di log output
3. Periksa beberapa penyebab umum:

| Error | Cause | Fix |
|-------|-------|-----|
| `java.lang.RuntimeException: Unable to start activity` | Activity tidak terdaftar | Pastikan MainActivity di AndroidManifest.xml |
| `SQLiteException` | Room database corrupt | Uninstall app + clear data |
| `NullPointerException` | ViewModel not initialized | Periksa ViewModelFactory |

---

### **❌ Dark Mode Tidak Bekerja**

**Gejala**: App tetap light mode meskipun system dark mode aktif

**Solusi:**
1. Verifikasi API 24+ pada emulator/device
2. Periksa: Settings → Display → Dark theme → ON
3. Restart app
4. Jika masih tidak bekerja:
   - Buka `res/values-night/colors.xml`
   - Pastikan warna-warna didefinisikan

---

### **❌ Offline Mode Tidak Menyimpan Data**

**Gejala**: Saat online → offline, data tidak ada

**Solusi:**
1. **Pertama kali**: Harus ada koneksi internet untuk sync data pertama
2. **Periksa izin penyimpanan**:
   - Android 6+: Settings → Apps → Converter → Permissions → Storage
3. **Clear app cache**:
   - Settings → Apps → Converter → Storage → Clear Cache
4. **Coba di emulator**: Emulator sering lebih reliable untuk testing offline

---

### **❌ Build Error: `Cannot find symbol`**

**Gejala**: Compile error dengan pesan `cannot find symbol`

**Solusi:**
1. Periksa apakah import statement benar
2. Jalankan: `./gradlew clean`
3. Invalidate caches di Android Studio

---

### **⚠️ Slow Build Performance**

**Solusi:**
```bash
# 1. Enable parallel build di gradle.properties:
org.gradle.parallel=true
org.gradle.workers.max=4

# 2. Enable caching:
org.gradle.caching=true

# 3. Upgrade Gradle:
./gradlew wrapper --gradle-version 8.12
```

---

## ❓ Frequently Asked Questions (FAQ)

| Q | A |
|---|---|
| **Apakah butuh internet saat pakai app?** | Pertama kali currency tab dibuka: yes. Setelah itu: offline mode dengan cached data. |
| **Berapa jumlah currency yang support?** | 30+ mata uang utama dunia (USD, EUR, GBP, JPY, CNY, dll). |
| **Bisa edit unit conversion sendiri?** | Ya, edit `UnitConversionHelper.kt` untuk tambah/ubah conversion logic. |
| **Bagaimana dark mode otomatis?** | Mengikuti system setting Android (Settings → Display → Dark theme). |
| **Aplikasi data apa yang disimpan?** | Hanya currency rates (Room DB). Tidak ada tracking/analytics. |
| **Apakah aman untuk digunakan?** | Ya, aplikasi tidak collect data personal. Hanya menyimpan data konversi lokal. |

---

## 📊 API Reference

### **Currency API (ExchangeRate API)**

```
Base URL: https://api.exchangerate-api.com/
Endpoint: GET /v4/latest/{base}
Response: { "base": "USD", "rates": { "EUR": 0.92, "GBP": 0.73, ... }, "date": "2024-05-07" }
```

- **Gratis tanpa API key** untuk ~1500 requests/bulan
- Untuk unlimited requests, buat API key di https://www.exchangerate-api.com

---

## 🎨 Customization

### **Mengubah Warna Tema:**

Edit file `res/values/colors.xml` dan `res/values-night/colors.xml`

```xml
<color name="primary">#6366F1</color>         <!-- Indigo -->
<color name="secondary">#00BCD4</color>       <!-- Cyan -->
<color name="tertiary">#FF6B9D</color>        <!-- Pink -->
```

### **Menambah Currency Baru:**

Edit `CurrencyRepository.kt`:

```kotlin
companion object {
    val COMMON_CURRENCIES = listOf(
        "USD", "EUR", ... , "YOUR_NEW_CURRENCY"
    )

    val CURRENCY_NAMES = mapOf(
        ...
        "YOUR_NEW_CURRENCY" to "Your Currency Name"
    )
}
```

### **Menambah Unit Conversion:**

Edit `UnitConversionHelper.kt`, tambahkan function baru (misal untuk `convertVolume`), kemudian integrasikan ke fragment yang sesuai.

---

## 📋 Testing

### **Manual Testing Checklist:**

✓ **Currency Converter:**

- [ ] Input angka → hasil konversi langsung muncul
- [ ] Terbaca offline setelah first load
- [ ] Copy button berfungsi

✓ **Units Conversion:**

- [ ] Semua kategori dapat diseleksi
- [ ] Hasil multi-conversion akurat
- [ ] Decimal handling benar

✓ **Dark Mode:**

- [ ] Text terbaca di dark mode
- [ ] Tidak ada glitch pada transisi

✓ **Offline Mode:**

- [ ] Matikan internet → app masih berfungsi dengan cached data
- [ ] Nyalakan internet → data ter-update

---

## 📄 Lisensi & Kredit

- **Currency API**: [ExchangeRate API](https://www.exchangerate-api.com/) (Free)
- **Icons**: Android Material Design Icons
- **Libraries**: Retrofit, Room, Kotlin Coroutines (semua open-source)

---

## 📞 Support & Issues

Jika mengalami masalah:

1. Cek Android Studio Logcat untuk error messages
2. Buka file `AndroidManifest.xml`, pastikan permissions sudah added
3. Test di emulator dengan API 24+
4. Jika crash, lihat stack trace di Logcat

---

## 🎯 Future Enhancements (Optional)

- [ ] Infinite scroll untuk currency list
- [ ] History tracking konversi
- [ ] Widget untuk quick access
- [ ] Voice input untuk nilai konversi
- [ ] Share hasil konversi
- [ ] Multiple language support
- [ ] Custom unit creation
- [ ] Calculator built-in (+ - × ÷)

---

## ✅ Verifikasi Build

Sebelum release:

```bash
./gradlew clean build
./gradlew bundleRelease
```

---

**Build Status:** ✓ Ready to Run  
**Last Updated:** May 7, 2026  
**Version:** 1.0
