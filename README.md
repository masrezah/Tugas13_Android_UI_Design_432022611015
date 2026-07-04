# Tugas13_Android_UI_Design_432022611015

## Identitas

- Nama: Fathan Rezah Ardhiansa
- NIM: 432022611015
- Mata Kuliah: Pemrograman Android
- Tugas: Tugas 13 - App UI Design

## Ringkasan Aplikasi

Aplikasi ini dibuat untuk memenuhi Tugas 13 App UI Design. Aplikasi menerapkan konsep desain antarmuka Android dengan standar Material Design. Tampilan aplikasi dibuat sederhana, rapi, dan fungsional agar mudah digunakan pada perangkat Android, termasuk realme C55.

Fokus utama aplikasi ini adalah penerapan tema terang dan gelap, tipografi yang konsisten, komponen Material interaktif, pemindahan teks ke resource string, serta dukungan lokalisasi dan tata letak kanan-ke-kiri atau RTL.

## Fitur Utama

1. Menerapkan tema terang melalui file `res/values/themes.xml`.
2. Menerapkan tema gelap melalui file `res/values-night/themes.xml`.
3. Menggunakan palet warna dasar aplikasi seperti `colorPrimary`, `colorSecondary`, dan warna pendukung lainnya.
4. Menggunakan tipografi berbasis `TextAppearance.MaterialComponents`.
5. Seluruh ukuran teks menggunakan satuan `sp`.
6. Menggunakan komponen Material Design interaktif, yaitu:
   - `MaterialToolbar`
   - `MaterialCardView`
   - `TextInputLayout`
   - `TextInputEditText`
   - `MaterialButton`
   - `FloatingActionButton`
   - `BottomNavigationView`
   - `Snackbar`
7. Form identitas mahasiswa dapat digunakan untuk memasukkan nama dan NIM.
8. Data identitas disimpan secara lokal menggunakan `SharedPreferences`.
9. Seluruh teks yang terlihat oleh pengguna dipindahkan ke file `res/values/strings.xml`.
10. Aplikasi menyediakan file bahasa alternatif melalui `res/values-b+id/strings.xml`.
11. Layout mendukung RTL karena menggunakan atribut `start/end`, bukan `left/right`.

## Struktur Halaman Aplikasi

### 1. Beranda

Halaman Beranda berisi ringkasan tugas dan catatan implementasi. Halaman ini menunjukkan bahwa aplikasi menerapkan tema terang dan gelap, tipografi menggunakan satuan `sp`, komponen Material interaktif, serta penggunaan string resource.

### 2. Komponen

Halaman Komponen berisi form identitas mahasiswa. Pada halaman ini pengguna dapat mengisi nama dan NIM, menyimpan data, menghapus data, serta melihat pratinjau data yang sudah tersimpan. Halaman ini juga menunjukkan penggunaan beberapa komponen Material Design seperti `TextInputLayout`, `TextInputEditText`, `MaterialButton`, `MaterialCardView`, `FloatingActionButton`, dan `Snackbar`.

### 3. Bahasa

Halaman Bahasa berisi informasi lokalisasi aplikasi. Pada halaman ini ditampilkan bahasa perangkat yang sedang aktif dan keterangan bahwa aplikasi menggunakan string resource. Halaman ini juga menunjukkan bahwa layout sudah mendukung RTL dengan penggunaan atribut `start/end`.

## Bukti Visual

### 1. Light Mode - Beranda

![Light Mode Beranda](Screenshot/01_Light_Mode_Beranda.jpg)

### 2. Light Mode - Komponen

![Light Mode Komponen](Screenshot/02_Light_Mode_Komponen.jpg)

### 3. Dark Mode - Komponen

![Dark Mode Komponen](Screenshot/03_Dark_Mode_Komponen.jpg)

### 4. Snackbar Simpan Data

![Snackbar Simpan Data](Screenshot/04_Snackbar_Simpan_Data.jpg)

### 5. Localization Bahasa Indonesia

![Localization Bahasa Indonesia](Screenshot/05_Localization_Bahasa.jpg)

## Penjelasan Precedence Theme, Style, dan View Attributes

Urutan prioritas desain pada Android dimulai dari **View Attributes**, kemudian **Style**, lalu **Theme**. Jika sebuah komponen memiliki pengaturan warna, ukuran teks, atau properti tampilan yang sama pada ketiga bagian tersebut, maka nilai yang ditulis langsung pada view di file XML akan digunakan terlebih dahulu karena bersifat paling spesifik. Jika atribut langsung pada view tidak tersedia, Android akan mengambil nilai dari style yang diterapkan pada komponen tersebut. Jika style juga tidak mengatur nilai tersebut, maka Android akan menggunakan nilai global dari theme aplikasi. Dengan urutan ini, theme digunakan untuk mengatur tampilan umum aplikasi, style digunakan untuk menjaga konsistensi komponen yang berulang, sedangkan view attributes digunakan untuk penyesuaian khusus pada satu komponen tertentu.

## File Penting yang Digunakan

1. Tema Terang  
   Lokasi: `app/src/main/res/values/themes.xml`  
   Keterangan: Mengatur warna dan tema utama aplikasi.

2. Tema Gelap  
   Lokasi: `app/src/main/res/values-night/themes.xml`  
   Keterangan: Mengatur tampilan saat perangkat berada pada mode gelap.

3. String Utama  
   Lokasi: `app/src/main/res/values/strings.xml`  
   Keterangan: Menyimpan teks yang ditampilkan kepada pengguna.

4. Bahasa Alternatif  
   Lokasi: `app/src/main/res/values-b+id/strings.xml`  
   Keterangan: Menyediakan resource bahasa Indonesia.

5. Layout Utama  
   Lokasi: `app/src/main/res/layout/activity_main.xml`  
   Keterangan: Menyusun tampilan aplikasi.

6. Logika Aplikasi  
   Lokasi: `app/src/main/java/com/example/tugas13uidesign/MainActivity.kt`  
   Keterangan: Mengatur navigasi, input, penyimpanan data, dan Snackbar.
## Material Components yang Digunakan

Aplikasi ini menggunakan beberapa komponen dari Material Components Library. Komponen tersebut digunakan bukan hanya sebagai tampilan, tetapi juga memiliki fungsi di dalam aplikasi. `TextInputLayout` dan `TextInputEditText` digunakan untuk input nama dan NIM. `MaterialButton` digunakan untuk tombol simpan dan hapus data. `MaterialCardView` digunakan untuk menampilkan konten dalam bentuk kartu. `BottomNavigationView` digunakan untuk berpindah halaman. `FloatingActionButton` digunakan sebagai tombol aksi tambahan. `Snackbar` digunakan untuk menampilkan pesan setelah pengguna melakukan aksi tertentu.

## Cara Menjalankan Aplikasi

1. Buka proyek ini menggunakan Android Studio.
2. Jalankan **Sync Project with Gradle Files**.
3. Pilih emulator atau perangkat Android.
4. Tekan tombol **Run**.
5. Uji aplikasi pada Light Mode dan Dark Mode.
6. Uji halaman Bahasa untuk melihat informasi lokalisasi.

## Catatan Kompatibilitas

- `minSdk`: 23
- `targetSdk`: 36
- Bahasa pemrograman: Kotlin
- Tampilan dibuat responsif untuk perangkat Android umum.
- Aplikasi sudah diuji pada perangkat realme C55.

## Status Ketuntasan Tugas

- Penyelesaian Pathway Lesson 13: Selesai dikerjakan secara mandiri.
- Tema Terang: Sudah diterapkan.
- Tema Gelap: Sudah diterapkan.
- Tipografi `sp`: Sudah diterapkan.
- Material Components: Sudah diterapkan.
- String Resource: Sudah diterapkan.
- Localization: Sudah diterapkan.
- RTL Support: Sudah diterapkan.
- Screenshot README: Sudah dilampirkan.