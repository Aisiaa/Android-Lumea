package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

// Font Prata untuk Tagline
val PrataFont = FontFamily(Font(R.font.prata_regular))

@Composable
fun WelcomeScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFB3D9),
                        Color(0xFFFFE0F0),
                        Color(0xFFFFFAFD)
                    )
                )
            )
    ) {
        // --- KONTEN UTAMA ---
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(100.dp))

            // Judul dengan STRONG PINK GLOW
            Text(
                text = "WELCOME, BESTIE!",
                style = TextStyle(
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    shadow = Shadow(
                        color = Color(0xFFFF0884).copy(alpha = 0.8f),
                        offset = Offset(0f, 0f),
                        blurRadius = 60f
                    ),
                    letterSpacing = 1.sp
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Logo LUMEA
            Image(
                painter = painterResource(id = R.drawable.lumea_logo),
                contentDescription = "Lumea Logo",
                modifier = Modifier.size(280.dp)
            )

            // Jarak dipersempit agar tagline dekat dengan logo
            Spacer(modifier = Modifier.height(8.dp))

            // Tagline
            Text(
                text = "Daily care, daily glow",
                fontFamily = PrataFont,
                fontSize = 22.sp,
                color = Color(0xFF757575)
            )
        }

        // --- DEKORASI PRODUK ---
        Image(
            painter = painterResource(id = R.drawable.product_mask),
            contentDescription = "Product Mask",
            modifier = Modifier
                .size(220.dp)
                .offset(x = (-80).dp, y = 500.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.product_serum),
            contentDescription = "Product Serum",
            modifier = Modifier
                .size(175.dp)
                .align(Alignment.TopEnd)
                .offset(x = 50.dp, y = 520.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.product_lipstick),
            contentDescription = "Product Facial Foam",
            modifier = Modifier
                .size(240.dp)
                .align(Alignment.BottomStart)
                .offset(x = (-100).dp, y = 70.dp)
        )

        Image(
            painter = painterResource(id = R.drawable.product_cream),
            contentDescription = "Product Cream",
            modifier = Modifier
                .size(320.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 150.dp, y = 120.dp)
        )

        // --- TOMBOL NEXT ---
        Button(
            onClick = { navController.navigate("login") },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 80.dp)
                .width(220.dp)
                .height(58.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFF48FB1)
            ),
            shape = RoundedCornerShape(30.dp),
            elevation = ButtonDefaults.buttonElevation(defaultElevation = 10.dp)
        ) {
            Text(
                text = "NEXT",
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                fontFamily = FontFamily.SansSerif,
                color = Color.White
            )
        }
    }
}