# Walkthrough - Modifikasi Profil Mahasiswa

Saya telah memperbarui project Anda sesuai dengan permintaan. Sekarang profil menampilkan data diri Anda, hobi, tombol share, dan fitur dark mode.

## Perubahan yang Dilakukan:

1. **Data Diri**: Nama diperbarui menjadi **Aranda Bimantara**, NIM menjadi **23083000171**, Jurusan menjadi **Sistem Informasi**, serta email dan telepon yang sesuai.
2. **Hobby Section**: Menambahkan Card baru dengan daftar hobi (Coding, Gaming, Reading, Traveling) dalam bentuk chip yang menarik.
3. **Foto Profil**: Mengganti placeholder icon dengan komponen `Image`. (Saat ini menggunakan icon launcher sebagai fallback; silakan tambahkan file `profile_picture` ke folder `res/drawable`).
4. **Tombol Share**: Menambahkan `OutlinedButton` di bagian bawah untuk berbagi profil.
5. **Dark Mode Toggle**: Menambahkan Switch di pojok kanan atas untuk berpindah tema secara instan.

## Hasil Verifikasi:

![Profil Baru Light Mode](file:///D:/Semester 6/Pemrograman Mobile/Fix Tugas/Week2_ProfilMahasiswa/.artifacts/b47ce879-0146-454d-94b1-cb6eb418ddbd/screenshot_light.png)

> [!TIP]
> **Cara Menggunakan Dark Mode**: Cukup geser Switch di bagian atas layar untuk melihat perubahan tema aplikasi secara real-time.

> [!IMPORTANT]
> **Foto Profil**: Untuk menggunakan foto asli, simpan foto Anda di `app/src/main/res/drawable/profile_picture.jpg` (atau .png) dan kode akan otomatis mendeteksinya jika Anda menyesuaikan referensi di `ProfileScreen.kt`.
