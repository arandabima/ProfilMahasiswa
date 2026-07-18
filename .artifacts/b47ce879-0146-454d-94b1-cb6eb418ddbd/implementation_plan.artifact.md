# Final Implementation Plan - Profil Mahasiswa Modifikasi Lengkap

Rencana ini mencakup semua permintaan modifikasi: pembaruan data diri, fitur hobi, foto profil dari drawable, fungsi share profil, dan toggle dark mode yang terintegrasi dengan tema Material 3.

## Proposed Changes

### [MODIFY] [MainActivity.kt](file:///D:/Semester 6/Pemrograman Mobile/Fix Tugas/Week2_ProfilMahasiswa/app/src/main/java/com/example/profilmahasiswa/MainActivity.kt)
- Menambahkan state `isDarkMode` menggunakan `remember` dan `mutableStateOf`.
- Mengatur `ProfilMahasiswaTheme` agar menerima state tersebut.
- Memanggil `ProfileScreen` sebagai screen utama dan melewatkan fungsi pengubah state tema.

### [MODIFY] [ProfileScreen.kt](file:///D:/Semester 6/Pemrograman Mobile/Fix Tugas/Week2_ProfilMahasiswa/app/src/main/java/com/example/profilmahasiswa/screens/ProfileScreen.kt)

#### 1. State Management & Editing
- Menambahkan state untuk: `nama`, `nim`, `jurusan`, `email`, `telepon`, `alamat`.
- Implementasi logika edit: Jika `isEditing = true`, UI akan menampilkan `OutlinedTextField` agar data dapat diubah.

#### 2. Data Diri
- Memperbarui data default menjadi:
  - Nama: Aranda Bimantara
  - NIM: 23083000171
  - Jurusan: Sistem Informasi
  - Email: arandabimantara100@gmail.com
  - Telepon: 08125976611

#### 3. Hobby Section
- Membuat Composable `HobbyCard` dengan judul "Hobby Saya".
- Menampilkan daftar hobi (Coding, Gaming, Reading, Traveling, Photography) dalam layout `Column`.

#### 4. Foto Profil
- Menggunakan `painterResource(R.drawable.profile_picture)`.
- **Note**: User harus menambahkan file `profile_picture.jpg/png` ke folder `res/drawable`. Saya akan menyediakan fallback `ic_launcher_foreground` agar aplikasi tidak error saat pertama kali dijalankan.

#### 5. Share Profile
- Menambahkan `OutlinedButton` "Share Profile".
- Menggunakan `LocalContext` untuk memulai Intent `ACTION_SEND` yang berisi detail profil lengkap.

#### 6. Dark Mode Toggle
- Menambahkan `Switch` di `TopAppBar` yang terhubung ke state tema di `MainActivity`.

## User Review Required

> [!IMPORTANT]
> **Foto Profil**: Anda perlu menyalin foto Anda ke folder `app/src/main/res/drawable/` dan mengganti namanya menjadi `profile_picture.png` (atau format lain sesuai ekstensi). Jika file tidak ada, aplikasi akan menampilkan icon default.

## Verification Plan

### Manual Verification
1. **Dark Mode**: Geser switch di Top Bar, pastikan seluruh UI (background, card, text) berganti tema.
2. **Edit Data**: Klik tombol Edit, ubah nama/NIM, klik Simpan. Pastikan data tersimpan di state.
3. **Share Intent**: Klik "Share Profile", pastikan muncul menu pilihan aplikasi untuk berbagi teks profil.
4. **Layout**: Pastikan Card Hobby muncul di bawah statistik akademik dan semua elemen responsif saat di-scroll.
