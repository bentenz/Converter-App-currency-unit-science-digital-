# 🚀 QUICK START GUIDE

## ⚡ 5 Menit Setup

### Step 1: Buka Project di Android Studio

1. **Android Studio** → File → Open
2. Pilih folder `UnitCurrencyConverter`
3. Tunggu Gradle sync selesai (5 menit pertama kali)

### Step 2: Jalankan Aplikasi

1. **Pilih Device/Emulator:**
   - Emulator: AVD Manager → Create baru atau jalankan existing
   - Device: Hubungkan USB, enable USB debugging

2. **Klik Run (Shift + F10)** atau:
   - Build → Make Project
   - Kemudian Run → Run 'app'

3. **Tunggu instalasi selesai** ✓

### Step 3: Coba Semua Fitur

- **Currency Tab**: Input USD → EUR, buka internet pertama kali
- **Units Tab**: Pilih Length, input 1 meter → lihat semua konversi
- **Science Tab**: Pilih Speed, input 100 km/h
- **Digital Tab**: Input 1 GB → lihat dalam MB, TB, etc
- **Favorites Tab**: Kosong (belum ada saved)

---

## 🔧 Troubleshooting Cepat

| Problem                  | Solution                                |
| ------------------------ | --------------------------------------- |
| **Gradle sync fail**     | File → Invalidate Caches → Restart      |
| **Device not detected**  | Restart Android Studio + device         |
| **Build error**          | Build → Clean Project, then Build again |
| **API error**            | Turn on internet, wait 10 seconds       |
| **App crash on startup** | Check Logcat, file bug report           |

---

## 📱 Test Cases

Coba setiap tab:

### Currency Tab ✓

```
From: USD
To: EUR
Amount: 100
Expected: ~92 (depends on current rate)
```

### Units Tab ✓

```
Category: Length
Input Unit: Meter
Input Value: 1
Expected:
- Kilometer: 0.001
- Mile: 0.000621371
- Feet: 3.28084
- Inch: 39.3701
```

### Science Tab ✓

```
Type: Speed
Input Unit: Kilometer per hour
Input Value: 100
Expected:
- Meter per second: ~27.78
- Mile per hour: ~62.14
```

### Digital Tab ✓

```
Input Unit: Gigabyte
Input Value: 1
Expected:
- Megabyte: 1024
- Kilobyte: 1048576
- Byte: 1073741824
```

---

## 📋 File Structure Quick View

```
app/src/main/
├── java/com/yourapp/converter/
│   ├── MainActivity.kt (entry point)
│   ├── ConverterApplication.kt (initialization)
│   ├── ui/fragments/ (4 main tabs)
│   ├── ui/viewmodels/ (logic)
│   ├── data/repository/ (API + DB)
│   └── utils/ (conversion logic)
├── res/
│   ├── layout/ (UI XML)
│   ├── values/ (strings, colors, themes)
│   ├── drawable/ (icons)
│   └── navigation/ (navigation graph)
└── AndroidManifest.xml
```

---

## 🎯 Key Features

✓ **Real-time Currency** with offline fallback  
✓ **Multi-unit Conversion** (1 input → all units)  
✓ **Dark Mode** automatic  
✓ **Material Design 3** UI  
✓ **No API Key Required** for currency

---

## 🔌 API Information

**Currency API (Free):**

```
https://api.exchangerate-api.com/v4/latest/{base}
```

- No API key needed
- ~1500 requests/month free tier
- Rates auto-cached for offline use

---

## ❓ FAQ

**Q: Apakah butuh internet?**  
A: Pertama kali currency tab dibuka, yes. Setelah itu, offline mode bekerja dengan cached data.

**Q: Bisa add custom unit?**  
A: Sekarang belum, edit `UnitConversionHelper.kt` untuk menambah conversion.

**Q: Bagaimana dark mode otomatis?**  
A: Mengikuti system setting. Ubah di Settings → Display → Dark theme.

**Q: Bisa share hasil konversi?**  
A: Sekarang copy ke clipboard. Share bisa ditambahkan di future update.

---

## ✅ Ready to Ship!

Aplikasi sudah siap untuk:

- Development
- Testing
- Production build (`./gradlew bundleRelease`)

Enjoy! 🎉
