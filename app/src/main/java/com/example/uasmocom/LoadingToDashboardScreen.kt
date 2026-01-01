package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

@Composable
fun LoadingToDashboardScreen(navController: NavController) {
    // Navigasi otomatis ke dashboard setelah 3 detik
    LaunchedEffect(Unit) {
        delay(3000)
        navController.navigate("dashboard") {
            popUpTo("loading_screen") { inclusive = true }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PinkGradient) // Menggunakan gradient dari file utama
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // 1. LOGO LUMEA - Ukuran diperbesar agar lebih dominan
            Image(
                painter = painterResource(id = R.drawable.lumea_logo),
                contentDescription = "Lumea Logo",
                modifier = Modifier.size(240.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // 2. TEKS UTAMA - Dengan penambahan Shadow Hitam sesuai Figma
            Text(
                text = "SAATNYA\nBERSINAR,\nBEST!",
                style = TextStyle(
                    fontSize = 48.sp, // Ukuran teks besar
                    fontWeight = FontWeight.Black,
                    color = Color(0xFFF4769E), // Warna F4769E
                    textAlign = TextAlign.Left,
                    lineHeight = 52.sp,
                    // Penambahan Shadow sesuai instruksi
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.25f), // Bayangan hitam transparan
                        offset = Offset(0f, 4f), // Posisi bayangan
                        blurRadius = 8f // Kehalusan bayangan
                    )
                ),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(20.dp))

            // 3. GARIS TENGAH
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.dp)
                    .background(Color(0xFFF4769E))
            )

            Spacer(modifier = Modifier.height(24.dp))

            // 4. DESKRIPSI BAWAH - Warna 8D7C86
            Text(
                text = "Investasi terbaik adalah dirimu sendiri.\nMari buat rencana harian untuk\nperawatan terbaikmu.",
                style = TextStyle(
                    fontSize = 15.sp,
                    color = Color(0xFF8D7C86),
                    textAlign = TextAlign.Center,
                    lineHeight = 22.sp
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Memberi ruang kosong di bawah agar konten terangkat sedikit ke atas
            Spacer(modifier = Modifier.height(60.dp))
        }
    }
}