package com.example.uasmocom

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.navigation.NavController

@Composable
fun ProfileScreen(navController: NavController) {
    var showEditProfile by remember { mutableStateOf(false) }
    var showSkinProfile by remember { mutableStateOf(false) }
    var showPrivacy by remember { mutableStateOf(false) }

    val maroonTua = Color(0xFFAF4768)
    val pinkFigma = Color(0xFFFDEAF7) // Warna sesuai settingan Figma kamu

    val bgGradient = Brush.verticalGradient(
        colors = listOf(Color(0xFFFFB3D9), Color(0xFFFFE0F0), Color(0xFFFFFAFD))
    )

    Scaffold(

    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(brush = bgGradient)
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ) {
            Text("Profile", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = maroonTua, modifier = Modifier.padding(16.dp))

            // --- HEADER CARD ---
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                shape = RoundedCornerShape(20.dp), color = Color.White
            ) {
                Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_manusia),
                        contentDescription = null,
                        modifier = Modifier.size(90.dp).clip(CircleShape).border(2.dp, Color(0xFFFFCEE7), CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text("Hi, Difaa!", fontSize = 24.sp, fontWeight = FontWeight.Black, color = maroonTua)
                        Text("adifayunia@email.com", fontSize = 14.sp, color = maroonTua.copy(alpha = 0.7f))
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // --- KOTAK NOTIFIKASI (Teks 2 Baris) ---
            Surface(
                modifier = Modifier.padding(horizontal = 16.dp).fillMaxWidth(),
                shape = RoundedCornerShape(20.dp), color = Color(0xFFFFD1E1).copy(alpha = 0.5f),
                border = BorderStroke(1.dp, maroonTua)
            ) {
                Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Selesaikan pengaturan profil Anda", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = maroonTua, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Tetapkan tipe kulit dan tujuan Anda untuk mendapatkan rekomendasi yang dipersonalisasi.",
                        fontSize = 14.sp, color = maroonTua.copy(alpha = 0.9f), textAlign = TextAlign.Center, lineHeight = 20.sp, maxLines = 2
                    )
                }
            }

            // --- MENU AKUN ---
            Text("Akun", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = maroonTua, modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 8.dp))
            ProfileMenuItemPng("Ubah Profil", "Perbarui informasi pribadi Anda", R.drawable.ic_edit_profile, maroonTua, pinkFigma) { showEditProfile = true }
            ProfileMenuItemPng("Profil Kulit", "Perbarui jenis kulit, masalah kulit, dan tujuan Anda", R.drawable.ic_skin_profile, maroonTua, pinkFigma) { showSkinProfile = true }
            ProfileMenuItemPng("Privasi & Keamanan", "Kelola keamanan akun", R.drawable.ic_security, maroonTua, pinkFigma) { showPrivacy = true }

            // --- NOTIFIKASI (Sekarang Bisa Dipencet ke Halaman Notifikasi) ---
            Text("Notification Preferences", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = maroonTua, modifier = Modifier.padding(start = 16.dp, top = 24.dp, bottom = 8.dp))

            // Menambahkan aksi navigasi saat diklik
            NotificationSettingItemPng("Suara", "Putar suara untuk notifikasi", R.drawable.ic_sound, maroonTua, pinkFigma) {
                navController.navigate("notifikasi")
            }
            NotificationSettingItemPng("Getaran", "Bergetar untuk notifikasi", R.drawable.ic_vibrate, maroonTua, pinkFigma) {
                navController.navigate("notifikasi")
            }

            Spacer(Modifier.height(32.dp))

            Button(
                onClick = { navController.navigate("login") },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp).height(60.dp),
                colors = ButtonDefaults.buttonColors(containerColor = maroonTua),
                shape = RoundedCornerShape(15.dp)
            ) {
                Text("Keluar Akun", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
            }
            Spacer(Modifier.height(120.dp))
        }
    }

    // --- DIALOG EDIT PROFILE ---
    if (showEditProfile) {
        CustomDialogBase(onDismiss = { showEditProfile = false }, title = "Ubah Profil") {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                EditFieldCustom("Nama", "Yunia Putri Adifa", Icons.Default.Person, pinkFigma)
                EditFieldCustom("Email", "adifayuniaputri@gmail.com", Icons.Default.Email, pinkFigma)
                EditFieldCustom("Ubah Password", "**********", Icons.Default.Lock, pinkFigma)
                EditFieldCustom("Konfirmasi Password", "**********", Icons.Default.Lock, pinkFigma)
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = { showEditProfile = false }, modifier = Modifier.weight(1f).height(50.dp), border = BorderStroke(1.dp, maroonTua)) { Text("Batal", fontSize = 16.sp, color = maroonTua) }
                    Button(onClick = { showEditProfile = false }, modifier = Modifier.weight(1f).height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = maroonTua)) { Text("Simpan", fontSize = 16.sp) }
                }
            }
        }
    }

    // --- DIALOG PROFIL KULIT ---
    if (showSkinProfile) {
        CustomDialogBase(onDismiss = { showSkinProfile = false }, title = "Profil Kulit") {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                SkinTagSection("Tipe Kulit", listOf("Berminyak", "Kering", "Kombinasi", "Sensitif", "Normal"), maroonTua)
                SkinTagSection("Kondisi Kulit", listOf("Berjerawat", "Kering", "Pigmentasi", "Penuaan", "Sensitif", "Pori-pori Besar", "Kusam", "Mata Panda", "Kerutan"), maroonTua)
                SkinTagSection("Tujuan Kulit", listOf("Cerah", "Sedang", "Gelap"), maroonTua)
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = { showSkinProfile = false }, modifier = Modifier.weight(1f).height(50.dp), border = BorderStroke(1.dp, maroonTua)) { Text("Batal", fontSize = 16.sp, color = maroonTua) }
                    Button(onClick = { showSkinProfile = false }, modifier = Modifier.weight(1f).height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = maroonTua)) { Text("Simpan", fontSize = 16.sp) }
                }
            }
        }
    }

    // --- DIALOG PRIVASI ---
    if (showPrivacy) {
        CustomDialogBase(onDismiss = { showPrivacy = false }, title = "Privasi & Keamanan") {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Informasi Akun", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = maroonTua, modifier = Modifier.fillMaxWidth())
                Spacer(Modifier.height(12.dp))
                Surface(color = pinkFigma, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(18.dp)) {
                        Text("Nama : Yunia Putri Adifa", fontSize = 16.sp)
                        Text("Email : adifayuniaputri@gmail.com", fontSize = 16.sp)
                        Text("Pembuatan Akun : 26/12/2025", fontSize = 16.sp)
                        Text("Pembaruan Terakhir : 29/12/2025", fontSize = 16.sp)
                    }
                }
                Spacer(Modifier.height(24.dp))
                OutlinedButton(onClick = { showPrivacy = false }, modifier = Modifier.width(120.dp).height(50.dp).align(Alignment.End), border = BorderStroke(1.dp, maroonTua)) { Text("Tutup", fontSize = 16.sp, color = maroonTua) }
            }
        }
    }
}

// --- FUNGSI ITEM NOTIFIKASI (DIPERBAIKI AGAR BISA DIPENCET) ---
@Composable
fun NotificationSettingItemPng(title: String, subtitle: String, iconRes: Int, color: Color, bgColor: Color, onClick: () -> Unit) {
    var checked by remember { mutableStateOf(true) }
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable { onClick() }, // Menambahkan fungsi klik pada seluruh area kartu
        shape = RoundedCornerShape(15.dp),
        color = bgColor
    ) {
        Row(Modifier.padding(horizontal = 18.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(45.dp), shape = RoundedCornerShape(10.dp), color = Color.White) {
                Image(painter = painterResource(id = iconRes), contentDescription = null, modifier = Modifier.padding(10.dp))
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 17.sp, color = color, fontWeight = FontWeight.Bold)
                Text(subtitle, fontSize = 12.sp, color = color.copy(alpha = 0.6f))
            }
            Switch(
                checked = checked,
                onCheckedChange = { checked = it },
                colors = SwitchDefaults.colors(checkedTrackColor = color, checkedThumbColor = Color.White)
            )
        }
    }
}

// --- FUNGSI PENDUKUNG LAINNYA ---
@Composable
fun CustomDialogBase(onDismiss: () -> Unit, title: String, content: @Composable () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(modifier = Modifier.fillMaxWidth().wrapContentHeight(), shape = RoundedCornerShape(24.dp), color = Color.White) {
            Column(Modifier.padding(24.dp)) {
                Text(title, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFFAF4768), modifier = Modifier.fillMaxWidth().padding(bottom = 20.dp), textAlign = TextAlign.Center)
                content()
            }
        }
    }
}

@Composable
fun EditFieldCustom(label: String, value: String, icon: ImageVector, bgColor: Color) {
    Column {
        Text(label, fontSize = 15.sp, fontWeight = FontWeight.Bold, color = Color(0xFFAF4768), modifier = Modifier.padding(bottom = 6.dp))
        OutlinedTextField(
            value = value, onValueChange = {},
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(12.dp),
            leadingIcon = { Icon(icon, contentDescription = null, tint = Color(0xFFAF4768)) },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFFFCEE7),
                unfocusedContainerColor = bgColor,
                focusedContainerColor = bgColor
            )
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SkinTagSection(title: String, tags: List<String>, color: Color) {
    Column {
        Text(title, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = color)
        Spacer(Modifier.height(10.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            tags.forEach { tag ->
                Surface(border = BorderStroke(1.dp, Color(0xFFFFCEE7)), shape = RoundedCornerShape(10.dp), color = Color.White) {
                    Text(tag, modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp), fontSize = 14.sp, color = color)
                }
            }
        }
    }
}

@Composable
fun ProfileMenuItemPng(title: String, subtitle: String, iconRes: Int, color: Color, bgColor: Color, onClick: () -> Unit) {
    Surface(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp).clickable { onClick() }, shape = RoundedCornerShape(15.dp), color = bgColor) {
        Row(Modifier.padding(18.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(45.dp), shape = RoundedCornerShape(10.dp), color = Color.White) {
                Image(painter = painterResource(id = iconRes), contentDescription = null, modifier = Modifier.padding(10.dp))
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(title, fontSize = 17.sp, color = color, fontWeight = FontWeight.Bold)
                Text(subtitle, fontSize = 12.sp, color = color.copy(alpha = 0.6f))
            }
            Icon(Icons.Default.KeyboardArrowRight, contentDescription = null, tint = color)
        }
    }
}

@Composable
fun CustomBottomBarProfile(navController: NavController) {
    val maroonTua = Color(0xFFAF4768)
    Surface(modifier = Modifier.fillMaxWidth().height(105.dp), shape = RoundedCornerShape(topStart = 45.dp, topEnd = 45.dp), color = Color(0xFFFFCEE7)) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceEvenly, verticalAlignment = Alignment.CenterVertically) {
            val menus = listOf("Beranda" to R.drawable.ic_home, "Produk" to R.drawable.ic_skin, "Progress" to R.drawable.ic_prog, "Tips" to R.drawable.ic_idea, "Profil" to R.drawable.ic_profile)
            menus.forEach { (name, icon) ->
                val isSelected = name == "Profil"
                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.clip(RoundedCornerShape(30.dp)).background(if (isSelected) maroonTua else Color.Transparent).clickable {
                    if (name == "Beranda") navController.navigate("dashboard")
                    if (name == "Produk") navController.navigate("produk")
                    if (name == "Progress") navController.navigate("progress")
                }.padding(horizontal = 12.dp, vertical = 8.dp)) {
                    Icon(painterResource(id = icon), contentDescription = name, tint = if (isSelected) Color.White else maroonTua, modifier = Modifier.size(32.dp))
                    if (isSelected) { Spacer(Modifier.width(6.dp)); Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp) }
                }
            }
        }
    }
}