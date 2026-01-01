package com.example.uasmocom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.*
import com.example.uasmocom.ui.theme.UasmocomTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UasmocomTheme {
                val navController = rememberNavController()
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route

                // Daftar rute yang akan menampilkan Bottom Bar
                val showBottomBarRoutes = listOf("dashboard", "produk", "progress", "profile", "tips")

                Scaffold(
                    bottomBar = {
                        if (currentRoute in showBottomBarRoutes) {
                            GlobalBottomBar(navController, currentRoute ?: "")
                        }
                    },
                    containerColor = Color.Transparent // Transparan agar gradient tembus
                ) { innerPadding ->
                    // PERBAIKAN: Gunakan fillMaxSize() tanpa padding(innerPadding)
                    // agar background gradient naik sampai ke atas status bar (Full Screen)
                    Box(modifier = Modifier.fillMaxSize()) {
                        NavHost(navController = navController, startDestination = "tampilan_awal") {
                            composable("tampilan_awal") { TampilanAwal(navController) }
                            composable("welcome") { WelcomeScreen(navController) }
                            composable("login") { LoginScreen(navController) }
                            composable("register") { RegisterScreen(navController) }
                            composable("skin_tone") { SkinToneScreen(navController) }
                            composable("skin_condition") { SkinConditionScreen(navController) }
                            composable("skin_type") { SkinTypeScreen(navController) }
                            composable("loading_screen") { LoadingToDashboardScreen(navController) }
                            composable("dashboard") { DashboardScreen(navController) }
                            composable("produk") { ProductScreen(navController) }
                            composable("progress") { ProgressScreen(navController) }
                            composable("profile") { ProfileScreen(navController) }
                            composable("notifikasi") { NotificationDetailScreen(navController) }
                            composable("tips") { TipsScreen() }
                            composable("routine_detail/{type}") { backStackEntry ->
                                val type = backStackEntry.arguments?.getString("type") ?: "pagi"
                                RoutineDetailScreen(navController, type)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun GlobalBottomBar(navController: NavController, currentRoute: String) {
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
                Triple("Beranda", "dashboard", R.drawable.ic_home),
                Triple("Produk", "produk", R.drawable.ic_skin),
                Triple("Progress", "progress", R.drawable.ic_prog),
                Triple("Tips", "tips", R.drawable.ic_idea),
                Triple("Profil", "profile", R.drawable.ic_profile)
            )

            menus.forEach { (name, route, icon) ->
                val isSelected = currentRoute == route
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (isSelected) maroonTua else Color.Transparent)
                        .clickable {
                            if (currentRoute != route) {
                                navController.navigate(route) {
                                    popUpTo("dashboard") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        }
                        .padding(horizontal = 12.dp, vertical = 8.dp)
                ) {
                    Icon(
                        painter = painterResource(id = icon),
                        contentDescription = null,
                        tint = if (isSelected) Color.White else maroonTua,
                        modifier = Modifier.size(32.dp)
                    )
                    if (isSelected) {
                        Spacer(Modifier.width(6.dp))
                        Text(name, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 14.sp)
                    }
                }
            }
        }
    }
}