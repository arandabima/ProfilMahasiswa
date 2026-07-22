package com.example.profilmahasiswa.screens

import android.content.Intent
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.profilmahasiswa.R
import com.example.profilmahasiswa.ui.theme.ProfilMahasiswaTheme

/**
 * ProfileScreen - Halaman utama profil mahasiswa dengan fitur lengkap.
 * 
 * Fitur:
 * 1. Data Diri & Kontak (Bisa diedit)
 * 2. Hobby Section (Card & List)
 * 3. Foto Profil (painterResource)
 * 4. Share Profile (Intent)
 * 5. Dark Mode Toggle
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    isDarkMode: Boolean,
    onDarkModeToggle: (Boolean) -> Unit
) {
    val context = LocalContext.current
    
    // ============================================
    // STATE MANAGEMENT
    // State untuk mode edit dan data profil
    // ============================================
    var isEditing by remember { mutableStateOf(false) }
    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }

    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUri = uri
    }
    
    // Data profil menggunakan state agar reaktif saat diedit
    var nama by remember { mutableStateOf("Aranda Bimantara") }
    var nim by remember { mutableStateOf("23083000171") }
    var jurusan by remember { mutableStateOf("Sistem Informasi") }
    var email by remember { mutableStateOf("arandabimantara100@gmail.com") }
    var telepon by remember { mutableStateOf("08125976611") }
    var alamat by remember { mutableStateOf("Malang, Jawa Timur") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Profil Mahasiswa", fontWeight = FontWeight.Bold)
                },
                actions = {
                    // Fitur 5: Dark Mode Toggle di TopAppBar
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (isDarkMode) Icons.Default.DarkMode else Icons.Default.LightMode,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onDarkModeToggle,
                            modifier = Modifier.padding(horizontal = 8.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Fitur 3: Foto Profil menggunakan painterResource() atau Coil AsyncImage
            ProfilePhotoSection(
                imageUri = selectedImageUri,
                isEditing = isEditing,
                onImageClick = { launcher.launch("image/*") }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ============================================
            // DATA DIRI SECTION (Fitur 1)
            // Mendukung tampilan Text atau TextField saat mode Edit
            // ============================================
            if (isEditing) {
                OutlinedTextField(
                    value = nama,
                    onValueChange = { nama = it },
                    label = { Text("Nama Lengkap") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nim,
                    onValueChange = { nim = it },
                    label = { Text("NIM") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = jurusan,
                    onValueChange = { jurusan = it },
                    label = { Text("Jurusan") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
            } else {
                Text(
                    text = nama,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "NIM: $nim",
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.School,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = jurusan,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Card Kontak
            ContactCard(
                isEditing = isEditing,
                email = email,
                onEmailChange = { email = it },
                telepon = telepon,
                onTeleponChange = { telepon = it },
                alamat = alamat,
                onAlamatChange = { alamat = it }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Fitur 2: Hobby Section
            HobbyCard()

            Spacer(modifier = Modifier.height(16.dp))

            // Card Statistik Akademik
            AcademicStatsCard()

            Spacer(modifier = Modifier.height(32.dp))

            // ============================================
            // ACTION BUTTONS
            // ============================================
            
            // Tombol Edit/Simpan
            Button(
                onClick = { isEditing = !isEditing },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isEditing) Color(0xFF4CAF50) else MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(
                    imageVector = if (isEditing) Icons.Default.Save else Icons.Default.Edit,
                    contentDescription = null
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = if (isEditing) "Simpan Profil" else "Edit Profil")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Fitur 4: Tombol Share Profile menggunakan Intent
            OutlinedButton(
                onClick = {
                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                        type = "text/plain"
                        putExtra(Intent.EXTRA_SUBJECT, "Profil Mahasiswa: $nama")
                        putExtra(Intent.EXTRA_TEXT, """
                            Detail Profil Mahasiswa:
                            Nama    : $nama
                            NIM     : $nim
                            Jurusan : $jurusan
                            Email   : $email
                            Telepon : $telepon
                        """.trimIndent())
                    }
                    context.startActivity(Intent.createChooser(shareIntent, "Bagikan Profil via"))
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
            ) {
                Icon(imageVector = Icons.Default.Share, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Share Profile")
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

/**
 * Section Foto Profil.
 * Menggunakan Image dengan painterResource() atau AsyncImage dari Coil.
 */
@Composable
fun ProfilePhotoSection(
    imageUri: Uri? = null,
    isEditing: Boolean = false,
    onImageClick: () -> Unit = {}
) {
    Box(contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(150.dp)
                .clip(CircleShape)
                .background(
                    Brush.verticalGradient(
                        listOf(
                            MaterialTheme.colorScheme.primaryContainer,
                            MaterialTheme.colorScheme.secondaryContainer
                        )
                    )
                )
                .border(4.dp, MaterialTheme.colorScheme.primary, CircleShape)
                .then(
                    if (isEditing) Modifier.clickable { onImageClick() } else Modifier
                ),
            contentAlignment = Alignment.Center
        ) {
            if (imageUri != null) {
                AsyncImage(
                    model = imageUri,
                    contentDescription = "Foto Profil",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            } else {
                // Gunakan file profile_picture di res/drawable
                // Fallback ke ic_launcher jika file belum ada
                Image(
                    painter = painterResource(id = R.drawable.ic_launcher_foreground),
                    contentDescription = "Foto Profil Default",
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(10.dp),
                    contentScale = ContentScale.Crop
                )
            }

            // Overlay Kamera saat mode edit
            if (isEditing) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Ganti Foto",
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
        }

        // Badge Aktif (Hanya tampil jika tidak sedang mengedit)
        if (!isEditing) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(end = 8.dp, bottom = 8.dp)
                    .size(32.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF4CAF50))
                    .border(2.dp, Color.White, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(18.dp))
            }
        }
    }
}

/**
 * Card Informasi Kontak.
 */
@Composable
fun ContactCard(
    isEditing: Boolean,
    email: String,
    onEmailChange: (String) -> Unit,
    telepon: String,
    onTeleponChange: (String) -> Unit,
    alamat: String,
    onAlamatChange: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "📞 Informasi Kontak", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            
            if (isEditing) {
                OutlinedTextField(value = email, onValueChange = onEmailChange, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = telepon, onValueChange = onTeleponChange, label = { Text("Telepon") }, modifier = Modifier.fillMaxWidth())
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = alamat, onValueChange = onAlamatChange, label = { Text("Alamat") }, modifier = Modifier.fillMaxWidth())
            } else {
                ContactItem(Icons.Default.Email, "Email", email)
                Spacer(modifier = Modifier.height(12.dp))
                ContactItem(Icons.Default.Phone, "Telepon", telepon)
                Spacer(modifier = Modifier.height(12.dp))
                ContactItem(Icons.Default.LocationOn, "Alamat", alamat)
            }
        }
    }
}

@Composable
fun ContactItem(icon: ImageVector, label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surface, RoundedCornerShape(12.dp)).padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(40.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primaryContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, label, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(text = value, fontSize = 14.sp, fontWeight = FontWeight.Medium)
        }
    }
}

/**
 * Card Hobby Saya. (Fitur 2)
 */
@Composable
fun HobbyCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "🎨 Hobby Saya", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            
            val hobbies = listOf(
                "Coding & App Development",
                "Gaming (Strategi & RPG)",
                "Membaca Artikel Teknologi",
                "Fotografi Alam",
                "Travelling ke Tempat Baru"
            )
            
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                hobbies.forEach { hobby ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(text = hobby, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}

@Composable
fun AcademicStatsCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(text = "📊 Statistik Akademik", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatBox("3.85", "IPK", MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                StatBox("120", "SKS", MaterialTheme.colorScheme.tertiary, Modifier.weight(1f))
                StatBox("6", "Sem", MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun StatBox(value: String, label: String, color: Color, modifier: Modifier) {
    Column(
        modifier = modifier.background(MaterialTheme.colorScheme.surface, RoundedCornerShape(15.dp)).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = value, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = color)
        Text(text = label, fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Preview(showBackground = true)
@Composable
fun ProfilePreview() {
    ProfilMahasiswaTheme {
        ProfileScreen(isDarkMode = false, onDarkModeToggle = {})
    }
}
