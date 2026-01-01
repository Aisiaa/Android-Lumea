package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun TipsScreen() {
    val maroonTua = Color(0xFFAF4768)
    val bgGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFB3D9), Color(0xFFFFE0F0), Color(0xFFFFFAFD))
    )

    val tipsList = listOf(
        TipsData(
            title = "Bantu Mencerahkan Kulit, 4 Skincare Beyond Ini Patut Dicoba!",
            description = "Skincare brightening saja nggak cukup untuk mencerahkan kulit. Saatnya mencoba skincare...",
            author = "by Salmanh",
            imageRes = R.drawable.ic_tips
        ),
        TipsData(
            title = "Bantu Mencerahkan Kulit, 4 Skincare Beyond Brightening Ini Patut Dicoba!",
            description = "Skincare brightening saja nggak cukup untuk mencerahkan kulit. Saatnya kamu mencoba skincare...",
            author = "by Salmanh",
            imageRes = R.drawable.ic_tips
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = bgGradient)
    ) {
        // --- HEADER (Sekarang di sebelah Kiri) ---
        Text(
            text = "Tips",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = maroonTua,
            modifier = Modifier.padding(start = 20.dp, top = 40.dp, bottom = 10.dp) // Padding kiri disesuaikan
        )

        // List Artikel
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            items(tipsList) { tip ->
                TipsCard(tip)
            }
            item { Spacer(modifier = Modifier.height(100.dp)) }
        }
    }
}

@Composable
fun TipsCard(tip: TipsData) {
    val maroonTua = Color(0xFFAF4768)

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column {
            Image(
                painter = painterResource(id = tip.imageRes),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .padding(12.dp)
                    .background(Color.LightGray, RoundedCornerShape(15.dp)),
                contentScale = ContentScale.Crop
            )

            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                Text(
                    text = tip.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = maroonTua,
                    lineHeight = 22.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = tip.description,
                    fontSize = 12.sp,
                    color = Color.Gray,
                    lineHeight = 16.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = tip.author,
                    fontSize = 11.sp,
                    color = Color.LightGray
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

data class TipsData(
    val title: String,
    val description: String,
    val author: String,
    val imageRes: Int
)