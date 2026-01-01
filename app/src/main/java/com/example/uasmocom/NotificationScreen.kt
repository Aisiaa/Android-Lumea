package com.example.uasmocom

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.compose.ui.draw.scale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationDetailScreen(navController: NavController) {
    val maroonTua = Color(0xFFAF4768)
    val pinkFigma = Color(0xFFFDEAF7)
    val bgGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFB3D9), Color(0xFFFFE0F0), Color(0xFFFFFAFD))
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Notifikasi", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = maroonTua) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = null, tint = maroonTua, modifier = Modifier.size(28.dp))
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.Transparent)
            )
        }
        // BottomBar dihapus dari sini karena sudah dipindah ke MainActivity agar tidak error
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = bgGradient)
                .padding(innerPadding)
                .padding(20.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Surface(
                    color = Color(0xFFE9B7C8).copy(alpha = 0.5f),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.size(45.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_pengingat),
                        contentDescription = null,
                        modifier = Modifier.padding(8.dp)
                    )
                }
                Spacer(Modifier.width(14.dp))
                Text("Pengingat Rutin", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = maroonTua)
            }

            Spacer(Modifier.height(24.dp))

            ReminderCard(
                title = "Rutinitas Pagi",
                desc = "Dapatkan pengingat untuk rutinitas perawatan kulit pagi Anda",
                iconRes = R.drawable.ic_morning_routine,
                iconBg = Color(0xFFFFF9C4),
                switchColor = Color(0xFFFFEB3B)
            )
            TimeSettingCard("Waktu Pagi", "08:00 AM", R.drawable.ic_clock_time, pinkFigma, maroonTua)

            Spacer(Modifier.height(20.dp))

            ReminderCard(
                title = "Rutinitas Malam",
                desc = "Dapatkan pengingat untuk rutinitas perawatan kulit malam Anda",
                iconRes = R.drawable.ic_night_routine,
                iconBg = Color(0xFFCFD8DC),
                switchColor = Color(0xFF455A64)
            )
            TimeSettingCard("Waktu Malam", "08:00 PM", R.drawable.ic_clock_time, pinkFigma, maroonTua)
        }
    }
}

@Composable
fun ReminderCard(title: String, desc: String, iconRes: Int, iconBg: Color, switchColor: Color) {
    var isChecked by remember { mutableStateOf(true) }
    Surface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(15.dp),
        color = Color.White,
        border = BorderStroke(1.2.dp, Color(0xFFFFCEE7))
    ) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(50.dp), shape = RoundedCornerShape(12.dp), color = iconBg) {
                Image(painter = painterResource(id = iconRes), contentDescription = null, modifier = Modifier.padding(10.dp))
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 17.sp)
                Text(desc, fontSize = 13.sp, color = Color.Gray, lineHeight = 18.sp)
            }
            Switch(
                checked = isChecked,
                onCheckedChange = { isChecked = it },
                colors = SwitchDefaults.colors(checkedTrackColor = switchColor),
                modifier = Modifier.scale(1.1f)
            )
        }
    }
}

@Composable
fun TimeSettingCard(label: String, time: String, iconRes: Int, bgColor: Color, textColor: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
        shape = RoundedCornerShape(15.dp),
        color = Color.White,
        border = BorderStroke(1.2.dp, Color(0xFFFFCEE7))
    ) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(50.dp), shape = RoundedCornerShape(12.dp), color = bgColor) {
                Image(
                    painter = painterResource(id = iconRes),
                    contentDescription = null,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(label, fontSize = 14.sp, color = Color.Gray)
                Text(time, fontWeight = FontWeight.ExtraBold, fontSize = 18.sp, color = textColor)
                Text("Ketuk untuk mengubah waktu", fontSize = 12.sp, color = Color.Gray)
            }
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(28.dp))
        }
    }
}