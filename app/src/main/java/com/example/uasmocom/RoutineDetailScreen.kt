package com.example.uasmocom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun RoutineDetailScreen(navController: NavController, type: String) {
    val title = if (type == "pagi") "Rutinitas Pagi" else "Rutinitas Malam"
    val headerIcon = if (type == "pagi") R.drawable.ic_sun else R.drawable.ic_moon

    val gradasiColors = listOf(
        Color(0xFFFFB3D9),
        Color(0xFFFFE0F0),
        Color(0xFFFFFAFD)
    )

    val maroonTua = Color(0xFFAF4768)
    val warnaNextBtn = Color(0xFFF185A7)
    val pinkGarisTegas = Color(0xFFF4769E)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = Brush.verticalGradient(colors = gradasiColors))
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(bottom = 40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "RUTINITAS-MU!",
                fontSize = 30.sp,
                fontWeight = FontWeight.Black,
                color = maroonTua,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp, vertical = 20.dp),
                textAlign = TextAlign.Start
            )

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(40.dp),
                color = Color.White,
                border = BorderStroke(1.5.dp, pinkGarisTegas)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(id = headerIcon),
                            contentDescription = null,
                            modifier = Modifier.size(48.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = title,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = maroonTua
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    HorizontalDivider(color = pinkGarisTegas.copy(alpha = 0.4f), thickness = 2.dp)
                    Spacer(modifier = Modifier.height(20.dp))

                    Text("Urutan Skincare Dasar", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF746666))
                    Text("Ini adalah rincian mendalam dari langkah-langkah perawatan kulit yang penting.", fontSize = 12.sp, color = Color.Gray)

                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        SkincareItem("Pembersih Wajah", R.drawable.ic_cleanser)
                        SkincareItem("Toner", R.drawable.ic_toner)
                        SkincareItem("Pelembab", R.drawable.ic_moisturizer)
                    }

                    Spacer(modifier = Modifier.height(35.dp))

                    Text("Langkah tambahan yang direkomendasikan.", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF746666))
                    Text("Langkah skincare lanjutan.", fontSize = 12.sp, color = Color.Gray)

                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        SkincareItem("Eksfoliasi", R.drawable.ic_exfoliating)
                        SkincareItem("Serum", R.drawable.ic_serum)
                        SkincareItem("Krim Mata", R.drawable.ic_eye_cream)
                        SkincareItem("Masker", R.drawable.ic_masker)
                    }
                }
            }

            Spacer(modifier = Modifier.height(50.dp))
            Box(
                modifier = Modifier
                    .size(85.dp)
                    .background(warnaNextBtn, CircleShape)
                    .clickable {
                        if (type == "pagi") {
                            navController.navigate("routine_detail/malam")
                        } else {
                            navController.navigate("dashboard")
                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(55.dp)
                )
            }
        }
    }
}

@Composable
fun SkincareItem(name: String, imageRes: Int) {
    var selected by remember { mutableStateOf(false) }
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .width(78.dp) // Penyesuaian lebar agar masker tidak kepotong
            .clickable { selected = !selected }
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = name,
            modifier = Modifier.size(75.dp) // Sedikit dikecilkan agar teks muat
        )
        Spacer(modifier = Modifier.height(8.dp))
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(if (selected) Color(0xFFF4769E) else Color(0xFFD9D9D9), CircleShape)
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = name,
            fontSize = 10.sp,
            color = Color.DarkGray,
            textAlign = TextAlign.Center,
            lineHeight = 12.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,
            overflow = TextOverflow.Visible // Memastikan teks terlihat
        )
    }
}