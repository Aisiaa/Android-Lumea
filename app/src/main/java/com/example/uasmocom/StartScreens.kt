package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

val LumeaGradient = Brush.verticalGradient(
    0.0f to Color(0xFFFFF5FB),        // Pink sangat pucat di atas
    0.3f to Color(0xFFFFE8F5),        // Pink pucat
    0.5f to Color(0xFFFFD5EE),        // Pink soft
    0.7f to Color(0xFFFFBDE5),        // Pink medium
    0.85f to Color(0xFFFFA5DC),       // Pink lebih pekat
    1.0f to Color(0xFFFF8DD3)         // Pink pekat di bawah
)

@Composable
fun TampilanAwal(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LumeaGradient)
            .clickable { navController.navigate("welcome") },
        contentAlignment = Alignment.Center
    ) {

        Image(
            painter = painterResource(id = R.drawable.lumea_logo),
            contentDescription = null,
            modifier = Modifier
                .size(280.dp)
                .offset(y = (-20).dp)
        )
    }
}