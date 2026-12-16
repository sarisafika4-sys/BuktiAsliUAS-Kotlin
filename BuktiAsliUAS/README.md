# BuktiAsliUAS (Android, Kotlin)
Package: id.ac.polbeng.sarishafika

## Menjalankan
1. Ekstrak ZIP, buka Android Studio (Koala 2024.1.1 atau lebih baru) > Open > folder `BuktiAsliUAS`.
2. Tunggu Gradle Sync selesai (butuh internet). Gradle JDK: 17 atau 21.
3. Pilih emulator/HP, klik Run.

## Yang perlu diganti
- URL API: `app/build.gradle`, baris `API_URL`, lalu Sync Now.
  Bawaan: https://dummyjson.com/products (data contoh).
- Biodata: `app/src/main/res/values/strings.xml`.
- Foto: hapus `res/drawable/foto_profil.xml`, lalu taruh `foto_profil.jpg` di folder yang sama.

## Jika memakai API Laravel di laptop
- Jalankan: `php artisan serve --host=0.0.0.0 --port=8000`
- Emulator: `http://10.0.2.2:8000/api/...`
- HP asli (satu WiFi): `http://IP-LAPTOP:8000/api/...`
- Endpoint harus mengembalikan JSON, bukan halaman web.
- URL gambar dari server tidak boleh memakai `127.0.0.1` atau `localhost`.
