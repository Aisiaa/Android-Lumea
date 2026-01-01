package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ProgressScreen(navController: NavController) {
    // State untuk kontrol tab
    var selectedTab by remember { mutableStateOf("Mingguan") }

    // Definisi Warna Tema agar Konsisten
    val maroonTua = Color(0xFFAF4768)
    val pinkSedang = Color(0xFFE598AD)
    val pinkSangatMuda = Color(0xFFFCE4EC)
    val bgGradient = Brush.verticalGradient(
        listOf(Color(0xFFFFB3D9), Color(0xFFFFE0F0), Color(0xFFFFFAFD))
    )

    // Scaffold Utama (Tanpa BottomBar lokal karena sudah di MainActivity)
    Scaffold(
        containerColor = Color.Transparent // Agar gradient background terlihat
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(bgGradient)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // --- HEADER TITLE ---
            Text(
                text = "PROGRESS-MU!",
                fontSize = 28.sp,
                fontWeight = FontWeight.Black,
                color = maroonTua,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 15.dp)
            )

            // --- KARTU KONSISTENSI (Persentase & Stats) ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Konsistensi Skincare",
                        fontWeight = FontWeight.Bold,
                        color = Color.Gray,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    // Lingkaran Persentase
                    Surface(
                        modifier = Modifier.size(100.dp),
                        shape = CircleShape,
                        color = maroonTua
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "86%",
                                color = Color.White,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    // Row untuk Total Hari & Streak
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        StatItemTerbaik(
                            modifier = Modifier.weight(1f),
                            value = "124",
                            label = "Total Hari Skincare",
                            iconRes = R.drawable.ic_ceklis
                        )
                        StatItemTerbaik(
                            modifier = Modifier.weight(1f),
                            value = "87",
                            label = "Streak (Hari)",
                            iconRes = R.drawable.ic_api
                        )
                    }
                }
            }

            // --- KARTU MOTIVASI / AWARD ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier.padding(15.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        modifier = Modifier.size(60.dp),
                        shape = RoundedCornerShape(15.dp),
                        color = pinkSangatMuda
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Image(
                                painter = painterResource(id = R.drawable.ic_medal_award),
                                contentDescription = "Medal",
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(15.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Bagus sekali! Kamu semakin meningkatkan kebiasaan perawatan kulitmu.",
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = maroonTua,
                            lineHeight = 18.sp
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Teruslah berupaya dan pertahankan kebiasaan baikmu. Konsistensi adalah kunci untuk kulit sehat!",
                            fontSize = 11.sp,
                            color = Color.Gray,
                            lineHeight = 15.sp
                        )
                    }
                }
            }

            // --- TAB SWITCHER (Mingguan / Bulanan) ---
            Surface(
                modifier = Modifier
                    .width(280.dp)
                    .height(50.dp),
                shape = RoundedCornerShape(25.dp),
                color = pinkSangatMuda.copy(alpha = 0.5f)
            ) {
                Row(modifier = Modifier.padding(4.dp)) {
                    listOf("Mingguan", "Bulanan").forEach { tab ->
                        val isSelected = selectedTab == tab
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                                .clip(RoundedCornerShape(25.dp))
                                .background(if (isSelected) maroonTua else Color.Transparent)
                                .clickable { selectedTab = tab },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = tab,
                                color = if (isSelected) Color.White else maroonTua,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(25.dp))

            // --- KARTU GRAFIK STATISTIK ---
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 30.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = if (selectedTab == "Mingguan") "Penyelesaian Harian (7 Hari Terakhir)" else "Penyelesaian Mingguan",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(30.dp))

                    // Area Grafik Batang
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                            .padding(horizontal = 10.dp),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.Bottom
                    ) {
                        if (selectedTab == "Mingguan") {
                            val data = listOf(0.9f, 0.85f, 0.45f, 0.95f, 0.1f, 0.9f, 0.92f)
                            data.forEach { h ->
                                Box(
                                    modifier = Modifier
                                        .width(28.dp)
                                        .fillMaxHeight(h)
                                        .background(
                                            color = if (h > 0.7f) maroonTua else if (h > 0.3f) pinkSedang else pinkSangatMuda,
                                            shape = RoundedCornerShape(topStart = 8.dp, topEnd = 8.dp)
                                        )
                                )
                            }
                        } else {
                            val data = listOf(0.75f, 0.65f, 0.9f, 0.8f)
                            data.forEach { h ->
                                Box(
                                    modifier = Modifier
                                        .width(45.dp)
                                        .fillMaxHeight(h)
                                        .background(
                                            color = pinkSedang,
                                            shape = RoundedCornerShape(topStart = 10.dp, topEnd = 10.dp)
                                        )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Label Sumbu X (Hari/Minggu)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        if (selectedTab == "Mingguan") {
                            listOf("Sen", "Sel", "Rab", "Kam", "Jum", "Sab", "Min").forEach {
                                Text(text = it, fontSize = 11.sp, color = Color.Gray)
                            }
                        } else {
                            listOf("Mgg 1", "Mgg 2", "Mgg 3", "Mgg 4").forEach {
                                Text(text = it, fontSize = 11.sp, color = Color.Gray)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(30.dp))

                    // Legend Grafik
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LegendItem(maroonTua, "100% Selesai")
                        Spacer(modifier = Modifier.width(15.dp))
                        LegendItem(pinkSedang, "50-99%")
                        Spacer(modifier = Modifier.width(15.dp))
                        LegendItem(pinkSangatMuda, "Terlewat")
                    }
                }
            }
        }
    }
}

// --- FUNGSI PEMBANTU (STAT ITEM) ---
@Composable
fun StatItemTerbaik(modifier: Modifier, value: String, label: String, iconRes: Int) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(Color(0xFFFFF0F5), RoundedCornerShape(24.dp))
            .padding(vertical = 15.dp, horizontal = 8.dp)
    ) {
        Image(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            modifier = Modifier.size(70.dp),
            contentScale = ContentScale.Fit
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = value,
            fontSize = 24.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFFAF4768)
        )
        Text(
            text = label,
            fontSize = 11.sp,
            color = Color.Gray,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp
        )
    }
}

// --- FUNGSI PEMBANTU (LEGEND) ---
@Composable
fun LegendItem(color: Color, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(12.dp)
                .background(color, RoundedCornerShape(3.dp))
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = text, fontSize = 10.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
    }
}