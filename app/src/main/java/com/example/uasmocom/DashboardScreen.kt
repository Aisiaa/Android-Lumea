package com.example.uasmocom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun DashboardScreen(navController: NavController) {
    // selectedMenu dihapus karena sudah diatur secara Global di MainActivity
    var selectedDate by remember { mutableStateOf("20\nSen") }

    Scaffold(
        // Background gradient tetap dipertahankan
        containerColor = Color.Transparent
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(Color(0xFFFFB3D9), Color(0xFFFFE0F0), Color(0xFFFFFAFD))
                    )
                )
                .padding(innerPadding), // Agar tidak tertutup menu bawah
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Memberi jarak sedikit dari atas agar lebih rapi
            Spacer(modifier = Modifier.height(50.dp))

            // --- BAGIAN KALENDER PINK (DESAIN ASLI KAMU) ---
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .height(140.dp),
                shape = RoundedCornerShape(40.dp),
                color = Color(0xFFF4769E)
            ) {
                Row(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 10.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val days = listOf(
                        "20" to "Sen", "21" to "Sel", "22" to "Rab",
                        "23" to "Kam", "24" to "Jum", "25" to "Sab", "26" to "Ming"
                    )
                    days.forEach { (date, day) ->
                        val fullDate = "$date\n$day"
                        val isDaySelected = selectedDate == fullDate
                        Surface(
                            shape = RoundedCornerShape(25.dp),
                            color = if (isDaySelected) Color(0xFFFFD1E1) else Color.White,
                            modifier = Modifier
                                .size(width = 46.dp, height = 105.dp)
                                .clickable { selectedDate = fullDate }
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Center
                            ) {
                                Text(text = date, fontSize = 18.sp, fontWeight = FontWeight.Black, color = Color.Black)
                                Text(text = day, fontSize = 12.sp, fontWeight = FontWeight.Normal, color = Color.Black)
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(40.dp))

            // --- KARTU RUTINITAS (DESAIN ASLI KAMU) ---
            Surface(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
                shape = RoundedCornerShape(40.dp),
                color = Color(0xFFFFCEE7),
                border = BorderStroke(1.dp, Color(0xFFAF4768))
            ) {
                Column(modifier = Modifier.padding(25.dp)) {
                    Text(
                        text = "RUTINITAS-MU!",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = Color(0xFFAF4768)
                    )
                    Text(
                        text = "Tetaplah pada rutinitas kamu — kemajuan datang dengan konsistensi.",
                        fontSize = 13.sp,
                        color = Color.Gray
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    // Tombol Rutinitas Pagi
                    Button(
                        onClick = { navController.navigate("routine_detail/pagi") },
                        modifier = Modifier.fillMaxWidth().height(85.dp),
                        shape = RoundedCornerShape(40.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF4769E))
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Text("Rutinitas Pagi", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = Color.White)
                            Spacer(Modifier.weight(1f))
                            Image(painter = painterResource(id = R.drawable.ic_sun), contentDescription = null, modifier = Modifier.size(50.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    // Tombol Rutinitas Malam
                    Button(
                        onClick = { navController.navigate("routine_detail/malam") },
                        modifier = Modifier.fillMaxWidth().height(85.dp),
                        shape = RoundedCornerShape(40.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF185D1))
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                            Text("Rutinitas Malam", fontWeight = FontWeight.ExtraBold, fontSize = 20.sp, color = Color.White)
                            Spacer(Modifier.weight(1f))
                            Image(painter = painterResource(id = R.drawable.ic_moon), contentDescription = null, modifier = Modifier.size(50.dp))
                        }
                    }
                }
            }
        }
    }
}