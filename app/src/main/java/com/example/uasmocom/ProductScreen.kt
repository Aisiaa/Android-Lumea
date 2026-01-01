package com.example.uasmocom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.KeyboardArrowLeft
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ProductScreen(navController: NavController) {
    var currentSlide by remember { mutableStateOf(0) }

    val welcomeGradient = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFFB3D9),
            Color(0xFFFFE0F0),
            Color(0xFFFFFAFD)
        )
    )

    Scaffold(
        floatingActionButton = {
            if (currentSlide == 0) {
                FloatingActionButton(
                    onClick = { currentSlide = 2 },
                    containerColor = Color(0xFFF48FB1),
                    contentColor = Color.White,
                    // PERBAIKAN: Tombol diubah menjadi bulat sempurna
                    shape = CircleShape,
                    modifier = Modifier.padding(bottom = 100.dp, end = 8.dp)
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Tambah", modifier = Modifier.size(30.dp))
                }
            }
        },
        containerColor = Color.Transparent
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = welcomeGradient)
                .padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            when (currentSlide) {
                0 -> ProductShelfSlide { currentSlide = 1 }
                1 -> ProductDetailSlide { currentSlide = 0 }
                2 -> AddProductSlide { currentSlide = 0 }
            }
        }
    }
}

@Composable
fun ProductShelfSlide(onProductClick: () -> Unit) {
    val products = listOf(
        Triple("COSRX", "Pembersih Wajah", R.drawable.ic_cleanser),
        Triple("SKIN1004", "Toner", R.drawable.ic_toner),
        Triple("SKIN1004", "Serum", R.drawable.ic_serum),
        Triple("COSRX", "Pelembab", R.drawable.ic_moisturizer),
        Triple("SKIN1004", "Tabir Surya", R.drawable.ic_sunscreen),
        Triple("COSRX", "Masker Wajah", R.drawable.ic_masker),
        Triple("COSRX", "Eksfoliasi", R.drawable.ic_exfoliating),
        Triple("SKIN1004", "Krim Mata", R.drawable.ic_eye_cream)
    )

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Spacer(modifier = Modifier.height(45.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("PRODUK-MU", fontSize = 24.sp, fontWeight = FontWeight.Black, color = Color(0xFFAF4768))
            Spacer(Modifier.width(8.dp))
            Text("✨", fontSize = 20.sp)
        }
        Spacer(Modifier.height(16.dp))

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 120.dp)
        ) {
            items(products) { item ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(230.dp) // Sedikit ditambah tingginya untuk mengakomodasi gambar besar
                        .border(BorderStroke(1.5.dp, Color(0xFFF4769E)), RoundedCornerShape(16.dp))
                        .clickable { onProductClick() }
                ) {
                    Column(
                        Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        // PERBAIKAN: Gambar Skincare diperbesar (size 130.dp)
                        Image(
                            painter = painterResource(id = item.third),
                            contentDescription = item.second,
                            modifier = Modifier.size(130.dp).weight(1f),
                            contentScale = ContentScale.Fit
                        )
                        Spacer(Modifier.height(8.dp))
                        // PERBAIKAN: Teks Brand diperbesar
                        Text(item.first, fontSize = 12.sp, color = Color.Gray, modifier = Modifier.fillMaxWidth())
                        // PERBAIKAN: Teks Jenis Produk diperjelas (Bold & Ukuran 14.sp)
                        Text(
                            item.second,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFFAF4768),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductDetailSlide(onBack: () -> Unit) {
    val pinkGaris = Color(0xFFF4769E)
    val pinkBaru = Color(0xFFFFCEE7)

    Column(modifier = Modifier.fillMaxSize()) {
        Spacer(modifier = Modifier.height(45.dp))
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.KeyboardArrowLeft,
                contentDescription = null,
                modifier = Modifier.size(30.dp).clickable { onBack() },
                tint = Color(0xFFAF4768)
            )
            Spacer(Modifier.width(8.dp))
            Text("Detail Produk", fontWeight = FontWeight.Bold, color = Color(0xFFAF4768), fontSize = 20.sp)
        }

        Column(
            Modifier.fillMaxSize().padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Surface(
                modifier = Modifier
                    .size(250.dp)
                    .border(BorderStroke(2.dp, pinkGaris), RoundedCornerShape(50.dp)),
                shape = RoundedCornerShape(50.dp),
                color = Color.White
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_cleanser),
                        contentDescription = null,
                        modifier = Modifier.size(180.dp) // Diperbesar juga di slide detail
                    )
                    Text("Pembersih Wajah", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFFAF4768))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                Modifier.fillMaxWidth().height(80.dp).background(pinkBaru, RoundedCornerShape(16.dp))
                    .border(BorderStroke(1.5.dp, pinkGaris), RoundedCornerShape(16.dp)).padding(16.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Text("Brand: COSRX", color = Color(0xFFAF4768), fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Box(
                Modifier.fillMaxWidth().height(150.dp).background(pinkBaru, RoundedCornerShape(16.dp))
                    .border(BorderStroke(1.5.dp, pinkGaris), RoundedCornerShape(16.dp)).padding(16.dp)
            ) {
                Text(
                    "Deskripsi Produk:\nSangat ampuh untuk membersihkan wajah tanpa membuat kulit kering.",
                    color = Color(0xFFAF4768),
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Composable
fun AddProductSlide(onBack: () -> Unit) {
    val abuBorder = Color(0xFF8D7C86)
    val abuIsiPudar = Color(0xFFFFF5F5).copy(alpha = 0.6f)
    val maroonTua = Color(0xFFAF4768)

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        Spacer(modifier = Modifier.height(45.dp))
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null,
                modifier = Modifier.size(30.dp).clickable { onBack() }, tint = maroonTua)
            Spacer(Modifier.width(8.dp))
            Text("Tambah Produk", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = maroonTua)
        }

        Column(Modifier.padding(horizontal = 24.dp)) {
            Text("Informasi Dasar", fontWeight = FontWeight.Bold, color = maroonTua)
            AddProductFieldWithBorder("Nama Produk", abuBorder, abuIsiPudar)
            AddProductFieldWithBorder("Brand", abuBorder, abuIsiPudar)

            Spacer(Modifier.height(16.dp))
            Text("Kategori*", fontWeight = FontWeight.Bold, color = maroonTua)

            Surface(
                modifier = Modifier.fillMaxWidth().height(56.dp).padding(vertical = 4.dp),
                shape = RoundedCornerShape(12.dp),
                color = abuIsiPudar,
                border = BorderStroke(0.3.dp, abuBorder)
            ) {
                Box(contentAlignment = Alignment.CenterStart, modifier = Modifier.padding(horizontal = 16.dp)) {
                    Text("Pilih Kategori", color = maroonTua.copy(alpha = 0.6f), fontSize = 14.sp)
                }
            }

            Spacer(Modifier.height(16.dp))
            Text("Jenis Penggunaan", fontWeight = FontWeight.Bold, color = maroonTua)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                UsageButtonFix("Pagi", Modifier.weight(1f), abuBorder, abuIsiPudar)
                UsageButtonFix("Malam", Modifier.weight(1f), abuBorder, abuIsiPudar)
            }
            Row(Modifier.fillMaxWidth().padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                UsageButtonFix("Mingguan", Modifier.weight(1f), abuBorder, abuIsiPudar)
                UsageButtonFix("Sesuai Kebutuhan", Modifier.weight(1f), abuBorder, abuIsiPudar)
            }

            Spacer(Modifier.height(16.dp))
            Box(Modifier.fillMaxWidth().height(143.dp)
                .background(abuIsiPudar, RoundedCornerShape(12.dp))
                .border(BorderStroke(0.3.dp, abuBorder), RoundedCornerShape(12.dp))
                .padding(12.dp)
            ) {
                Text("Deskripsi", color = maroonTua.copy(alpha = 0.6f), fontSize = 14.sp)
            }

            Spacer(Modifier.height(24.dp))

            Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                Button(
                    onClick = { onBack() },
                    modifier = Modifier.wrapContentWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = maroonTua),
                    shape = RoundedCornerShape(25.dp),
                    contentPadding = PaddingValues(horizontal = 40.dp)
                ) {
                    Text("Simpan Produk", fontWeight = FontWeight.Bold, color = Color.White, fontSize = 16.sp)
                }
            }
            Spacer(Modifier.height(30.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddProductFieldWithBorder(placeholder: String, borderColor: Color, backgroundColor: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp).height(56.dp),
        shape = RoundedCornerShape(12.dp),
        color = backgroundColor,
        border = BorderStroke(0.3.dp, borderColor)
    ) {
        TextField(
            value = "", onValueChange = {},
            placeholder = { Text(placeholder, fontSize = 14.sp, color = Color(0xFFAF4768).copy(alpha = 0.6f)) },
            modifier = Modifier.fillMaxSize(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                focusedTextColor = Color(0xFFAF4768),
                unfocusedTextColor = Color(0xFFAF4768)
            )
        )
    }
}

@Composable
fun UsageButtonFix(text: String, modifier: Modifier, borderColor: Color, backgroundColor: Color) {
    Surface(
        modifier = modifier.height(40.dp),
        shape = RoundedCornerShape(10.dp),
        color = backgroundColor,
        border = BorderStroke(0.3.dp, borderColor)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(text, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAF4768))
        }
    }
}

@Composable
fun CustomBottomBarProduct(navController: NavController) {
    val maroonTua = Color(0xFFAF4768)
    Surface(
        modifier = Modifier.fillMaxWidth().height(105.dp),
        shape = RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp),
        color = Color(0xFFFFCEE7)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val menus = listOf(
                "Beranda" to R.drawable.ic_home,
                "Produk" to R.drawable.ic_skin,
                "Progress" to R.drawable.ic_prog,
                "Tips" to R.drawable.ic_idea,
                "Profil" to R.drawable.ic_profile
            )
            menus.forEach { (name, icon) ->
                val isSelected = name == "Produk"
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (isSelected) maroonTua else Color.Transparent)
                        .clickable {
                            if (name == "Progress") navController.navigate("progress")
                            if (name == "Beranda") navController.navigate("dashboard")
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(painterResource(id = icon), null, tint = if (isSelected) Color.White else maroonTua, modifier = Modifier.size(32.dp))
                    if (isSelected) {
                        Spacer(Modifier.width(6.dp))
                        Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}