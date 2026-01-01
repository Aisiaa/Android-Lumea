package com.example.uasmocom

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.layout.ContentScale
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
val PinkGradient = Brush.verticalGradient(
    colors = listOf(
        Color(0xFFFFB3D9),
        Color(0xFFFFE0F0),
        Color(0xFFFFFAFD)
    )
)

/* =======================
   BASE LAYOUT
   ======================= */
@Composable
fun BaseSkinLayout(
    subtitle: String,
    description: String,
    navController: NavController,
    nextRoute: String,
    content: @Composable ColumnScope.() -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PinkGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            horizontalAlignment = Alignment.Start
        ) {
            Spacer(Modifier.height(110.dp))

            Text(
                text = "Halo, Best!",
                style = TextStyle(
                    fontFamily = FontFamily.SansSerif,
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    shadow = Shadow(
                        color = Color(0xFFFF0884).copy(alpha = 0.6f),
                        offset = Offset(2f, 8f),
                        blurRadius = 60f
                    )
                ),
                modifier = Modifier.padding(start = 15.dp)
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = subtitle,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.SansSerif,
                color = Color(0xFFAF4768),
                modifier = Modifier.padding(start = 15.dp)
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = description,
                fontSize = 16.sp,
                fontFamily = FontFamily.SansSerif,
                color = Color(0xFF8E8E8E),
                lineHeight = 22.sp,
                modifier = Modifier
                    .fillMaxWidth(0.9f)
                    .padding(start = 15.dp)
            )

            Spacer(Modifier.height(40.dp))

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                content()
            }

            Spacer(modifier = Modifier.weight(1f))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 60.dp),
                contentAlignment = Alignment.Center
            ) {
                Button(
                    onClick = { navController.navigate(nextRoute) },
                    modifier = Modifier
                        .width(220.dp)
                        .height(58.dp)
                        .shadow(12.dp, RoundedCornerShape(29.dp), spotColor = Color(0xFFF185A7)),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF185A7)),
                    shape = RoundedCornerShape(29.dp)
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
    }
}

/* =======================
   SCREEN 1 – SKIN TONE
   ======================= */
@Composable
fun SkinToneScreen(navController: NavController) {
    var sliderValue by remember { mutableFloatStateOf(0.5f) }
    val skinColors = listOf(Color(0xFFF9E4D4), Color(0xFFFFCD94), Color(0xFFEAC086), Color(0xFFD29D6B), Color(0xFFA67C52), Color(0xFF8D5524))

    val selectedSkinColor = remember(sliderValue) {
        val index = (sliderValue * (skinColors.size - 1)).toInt()
        val nextIndex = (index + 1).coerceAtMost(skinColors.size - 1)
        val fraction = (sliderValue * (skinColors.size - 1)) - index
        lerp(skinColors[index], skinColors[nextIndex], fraction)
    }

    val RightLeaningShape = GenericShape { size, _ ->
        moveTo(size.width * 0.4f, 0f)
        cubicTo(size.width * 0.9f, 0f, size.width * 1.1f, size.height * 0.3f, size.width, size.height * 0.6f)
        cubicTo(size.width * 0.9f, size.height * 0.95f, size.width * 0.6f, size.height, size.width * 0.3f, size.height)
        cubicTo(size.width * 0.05f, size.height, 0f, size.height * 0.8f, 0f, size.height * 0.5f)
        cubicTo(0f, size.height * 0.15f, size.width * 0.1f, 0f, size.width * 0.4f, 0f)
    }

    BaseSkinLayout(subtitle = "Pilih Warna Kulitmu!", description = "Pilih berdasarkan warna asli kamu. tanpa makeup atau efek pencahayaan", navController = navController, nextRoute = "skin_condition") {
        Box(modifier = Modifier.fillMaxWidth(0.85f).height(14.dp).background(Brush.horizontalGradient(skinColors), RoundedCornerShape(7.dp)), contentAlignment = Alignment.Center) {
            Slider(value = sliderValue, onValueChange = { sliderValue = it }, colors = SliderDefaults.colors(thumbColor = Color(0xFF80CBC4), activeTrackColor = Color.Transparent, inactiveTrackColor = Color.Transparent))
        }
        Spacer(Modifier.height(60.dp))
        Box(
            modifier = Modifier
                .size(170.dp)
                .background(selectedSkinColor, RightLeaningShape)
                .border(BorderStroke(2.dp, Color.White.copy(alpha = 0.5f)), RightLeaningShape)
        )
        Spacer(Modifier.height(30.dp))
        Text(text = "Medium", style = TextStyle(fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, fontFamily = FontFamily.SansSerif))
    }
}

/* =======================
   SCREEN 2 – SKIN CONDITION
   ======================= */
@Composable
fun SkinConditionScreen(navController: NavController) {
    val conditions = listOf("Jerawat", "Komedo", "Bekas Jerawat", "Kulit Kusam", "Flek Hitam", "Kulit Kering", "Pori-Pori Besar", "Kemerahan")
    val specialCondition = "Garis Halus & Kerutan"
    val selectedConditions = remember { mutableStateListOf<String>() }

    BaseSkinLayout(subtitle = "Pilih Kondisi Kulitmu Saat Ini!", description = "Pilih satu atau lebih sesuai kondisi kulit kamu.", navController = navController, nextRoute = "skin_type") {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            conditions.chunked(2).forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally)
                ) {
                    rowItems.forEach { condition ->
                        ConditionButton(
                            text = condition,
                            isSelected = selectedConditions.contains(condition),
                            modifier = Modifier.width(160.dp),
                            onClick = {
                                if (selectedConditions.contains(condition)) selectedConditions.remove(condition)
                                else selectedConditions.add(condition)
                            }
                        )
                    }
                }
                Spacer(Modifier.height(16.dp))
            }

            ConditionButton(
                text = specialCondition,
                isSelected = selectedConditions.contains(specialCondition),
                modifier = Modifier.wrapContentWidth(),
                onClick = {
                    if (selectedConditions.contains(specialCondition)) selectedConditions.remove(specialCondition)
                    else selectedConditions.add(specialCondition)
                }
            )
        }
    }
}

@Composable
fun ConditionButton(text: String, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(25.dp),
        border = BorderStroke(1.5.dp, Color(0xFFF48FB1).copy(alpha = 0.8f)),
        color = if (isSelected) Color(0xFFF185A7) else Color.White,
        shadowElevation = 6.dp,
        modifier = modifier
    ) {
        Text(
            text = text,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.SansSerif,
            color = if (isSelected) Color.White else Color(0xFF5A5A5A),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(vertical = 12.dp, horizontal = 24.dp)
        )
    }
}

/* =======================
   SCREEN 3 – SKIN TYPE (IMAGE CROP CIRCLE)
   ======================= */
@Composable
fun SkinTypeScreen(navController: NavController) {
    var selectedType by remember { mutableStateOf("") }

    val skinTypes = listOf(
        "Kulit Berminyak" to R.drawable.oil_skin,
        "Kulit Kombinasi" to R.drawable.comb_skin,
        "Kulit Kering" to R.drawable.dry_skin,
        "Kulit Normal" to R.drawable.normal_skin
    )

    BaseSkinLayout(
        subtitle = "Pilih Jenis Kulitmu Saat Ini!",
        description = "Pilih yang menggambarkan kondisi kulitmu.",
        navController = navController,
        nextRoute = "loading_screen"
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            skinTypes.chunked(2).forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(30.dp, Alignment.CenterHorizontally)
                ) {
                    row.forEach { (type, imageRes) ->
                        val isSelected = selectedType == type

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { selectedType = type }
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .size(135.dp)
                                    .shadow(
                                        elevation = if (isSelected) 25.dp else 0.dp,
                                        shape = CircleShape,
                                        spotColor = Color(0xFFFF0884),
                                        ambientColor = Color(0xFFFF0884)
                                    )
                                    .clip(CircleShape)
                                    .background(Color.White)
                                    .border(
                                        BorderStroke(
                                            width = if (isSelected) 3.dp else 1.dp,
                                            color = if (isSelected) Color(0xFFFF0884) else Color.Transparent
                                        ),
                                        CircleShape
                                    )
                            ) {
                                // OTOMATIS JADI BULAT MESKI ASLINYA KOTAK
                                Image(
                                    painter = painterResource(id = imageRes),
                                    contentDescription = type,
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape), // Memotong gambar jadi bulat
                                    contentScale = ContentScale.Crop // Agar gambar memenuhi lingkaran
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                text = type,
                                fontSize = 15.sp,
                                fontWeight = if (isSelected) FontWeight.ExtraBold else FontWeight.Bold,
                                fontFamily = FontFamily.SansSerif,
                                color = if (isSelected) Color(0xFFFF0884) else Color(0xFF424242)
                            )
                        }
                    }
                }
            }
        }
    }
}