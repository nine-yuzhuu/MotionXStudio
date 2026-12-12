# MotionX Studio — Android native starter

Project ini menggunakan Java + XML, bukan WebView.

## Versi build
- Android Gradle Plugin: 8.13.2
- Gradle: 8.13
- JDK: 17
- compileSdk: 36
- minSdk: 23

AGP 8.13 memerlukan Gradle 8.13 dan JDK 17. Pastikan toolchain Android SDK dan `aapt2` yang kompatibel dengan Termux sudah tersedia sebelum build.

## Langkah awal di Termux
1. Gunakan Termux versi terbaru dari sumber resminya.
2. Jalankan:
   ```sh
   pkg update && pkg upgrade
   pkg install openjdk-17 gradle unzip
   ```
3. Periksa:
   ```sh
   java -version
   gradle --version
   ```
   Pastikan Java menunjukkan versi 17.
4. Siapkan Android SDK untuk Termux dan atur `ANDROID_HOME` / `ANDROID_SDK_ROOT`. Build Android langsung di Termux pada perangkat ARM dapat memerlukan `aapt2` native yang cocok; jangan menganggap SDK Linux desktop akan selalu berjalan di Android.
5. Dari folder project, jalankan:
   ```sh
   gradle assembleDebug
   ```
6. Jika build sukses, APK berada di:
   `app/build/outputs/apk/debug/app-debug.apk`

## Isi prototype 0.1
- Native Activity Java dan layout XML
- Dark editor workspace
- Canvas preview sederhana
- Tambah layer teks dan shape
- Drag objek di canvas
- Playhead 10 detik dan kontrol play/pause/reset

## Belum tersedia
Keyframe interpolation, import media, audio, efek, project save/load, dan video export. Itu akan dibangun bertahap setelah fondasi aplikasi berhasil di-build dan diuji di perangkat.
