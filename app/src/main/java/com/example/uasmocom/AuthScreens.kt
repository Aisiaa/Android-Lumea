package com.example.uasmocom

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

/* =======================
   GRADIENT BACKGROUND
   ======================= */
val AuthGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0xFFFFC1DC),
        Color(0xFFFFE4F2),
        Color(0xFFFFFAFD)
    )
)

/* =======================
   LOGIN SCREEN
   ======================= */
@Composable
fun LoginScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthGradient),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 60.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.lumea_logo),
                contentDescription = null,
                modifier = Modifier.size(200.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // TAB LOGIN / REGISTER (Diperbesar & Bold)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Login",
                        color = Color(0xFF4A4A4A),
                        fontWeight = FontWeight.ExtraBold, // Lebih Bold
                        fontSize = 20.sp, // Ukuran diperbesar
                        fontFamily = FontFamily.SansSerif
                    )

                    Spacer(modifier = Modifier.width(45.dp))

                    Text(
                        text = "Register",
                        color = Color(0xFFEE99C3),
                        fontSize = 20.sp, // Ukuran diperbesar
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.SansSerif,
                        modifier = Modifier.clickable { navController.navigate("register") }
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Underline indicator
                Box(modifier = Modifier.width(160.dp).height(1.dp).background(Color(0xFFFFC1DC)))
                Box(modifier = Modifier.offset(x = (-48).dp).width(50.dp).height(3.dp).background(Color(0xFFFF6FAE)))
            }

            // FORM
            Column(modifier = Modifier.padding(horizontal = 40.dp, vertical = 30.dp)) {
                CustomInput("User Name")
                CustomInput("Password")

                Spacer(modifier = Modifier.height(60.dp))

                // Tombol Login (Bentuk Oval, Tidak Memanjang)
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Button(
                        onClick = { navController.navigate("skin_tone") },
                        modifier = Modifier
                            .width(180.dp) // Ukuran pas sesuai teks
                            .height(54.dp),
                        shape = RoundedCornerShape(27.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF185A7)),
                        elevation = ButtonDefaults.buttonElevation(6.dp)
                    ) {
                        Text(
                            text = "Login",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

/* =======================
   REGISTER SCREEN
   ======================= */
@Composable
fun RegisterScreen(navController: NavController) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthGradient),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(top = 50.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.lumea_logo),
                contentDescription = null,
                modifier = Modifier.size(160.dp)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "Login",
                        color = Color(0xFFEE99C3),
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Medium,
                        fontFamily = FontFamily.SansSerif,
                        modifier = Modifier.clickable { navController.popBackStack() }
                    )

                    Spacer(modifier = Modifier.width(45.dp))

                    Text(
                        text = "Register",
                        color = Color(0xFF4A4A4A),
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 20.sp,
                        fontFamily = FontFamily.SansSerif
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Box(modifier = Modifier.width(180.dp).height(1.dp).background(Color(0xFFFFC1DC)))
                Box(modifier = Modifier.offset(x = (52).dp).width(60.dp).height(3.dp).background(Color(0xFFFF6FAE)))
            }

            Column(modifier = Modifier.padding(horizontal = 40.dp, vertical = 20.dp)) {
                CustomInput("User Name")
                CustomInput("Email")
                CustomInput("Masukan Password")
                CustomInput("Masukan Kembali Password")

                Spacer(modifier = Modifier.height(40.dp))

                // Tombol Register (Bentuk Oval, Tidak Memanjang)
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    Button(
                        onClick = { },
                        modifier = Modifier
                            .width(200.dp)
                            .height(54.dp),
                        shape = RoundedCornerShape(27.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF185A7)),
                        elevation = ButtonDefaults.buttonElevation(6.dp)
                    ) {
                        Text(
                            text = "Register",
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White
                        )
                    }
                }
            }
        }
    }
}

/* =======================
   CUSTOM INPUT
   ======================= */
@Composable
fun CustomInput(label: String) {
    var text by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(
            text = label,
            color = Color(0xFFFF3F7B),
            fontSize = 14.sp, // Label sedikit lebih besar
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif
        )

        Spacer(modifier = Modifier.height(6.dp))

        TextField(
            value = text,
            onValueChange = { text = it },
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            textStyle = TextStyle(fontSize = 16.sp, fontFamily = FontFamily.SansSerif),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            singleLine = true
        )
    }
}