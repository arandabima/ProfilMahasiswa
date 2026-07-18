package com.example.profilmahasiswa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import com.example.profilmahasiswa.screens.ProfileEditScreen
import com.example.profilmahasiswa.screens.ProfileScreen
import com.example.profilmahasiswa.ui.theme.ProfilMahasiswaTheme

/**
 * MainActivity - Entry point aplikasi.
 *
 * Di Jetpack Compose, kita tidak lagi menggunakan XML layout.
 * Semua UI didefinisikan sebagai fungsi @Composable di dalam setContent { }.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge() // Menggunakan full screen edge-to-edge

        setContent {
            // State global untuk Dark Mode yang bisa diakses oleh screen
            var isDarkMode by remember { mutableStateOf(false) }

            // Theme membungkus seluruh UI agar konsisten
            ProfilMahasiswaTheme(darkTheme = isDarkMode) {
                // Memanggil screen utama dengan passing state tema
                ProfileScreen(
                    isDarkMode = isDarkMode,
                    onDarkModeToggle = { isDarkMode = it }
                )
            }
        }
    }
}
