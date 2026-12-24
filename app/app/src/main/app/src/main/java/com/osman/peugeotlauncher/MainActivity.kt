
package com.osman.peugeotlauncher

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Background = Color(0xFF080F1D)
private val CardColor = Color(0xFF111E32)
private val Blue = Color(0xFF19BFFF)
private val LightBlue = Color(0xFF65D5FF)
private val White = Color(0xFFF2F7FF)
private val Muted = Color(0xFF8295AF)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = android.graphics.Color.rgb(8, 15, 29)
        window.navigationBarColor = android.graphics.Color.rgb(8, 15, 29)

        setContent {
            PeugeotLauncher()
        }
    }
}

@Composable
fun PeugeotLauncher() {
    val context = LocalContext.current

    var currentTime by remember { mutableStateOf("--:--") }
    var currentDate by remember { mutableStateOf("") }
    var playing by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        while (true) {
            val now = Date()
            currentTime = SimpleDateFormat("HH:mm", Locale("tr", "TR")).format(now)
            currentDate = SimpleDateFormat(
                "EEEE, d MMMM yyyy",
                Locale("tr", "TR")
            ).format(now)
            delay(1000)
        }
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Blue,
            background = Background,
            surface = CardColor
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xFF101D32),
                            Background,
                            Color(0xFF060B14)
                        )
                    )
                )
                .padding(horizontal = 22.dp, vertical = 14.dp)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                horizontalArrangement = Arrangement.spacedBy(18.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {

                // SOL: MUZIK KARTI
                NeonCard(
                    modifier = Modifier
                        .weight(1.05f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.MusicNote,
                                contentDescription = null,
                                tint = Blue,
                                modifier = Modifier.size(25.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "ŞİMDİ ÇALIYOR",
                                color = LightBlue,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Column {
                            Box(
                                modifier = Modifier
                                    .size(88.dp)
                                    .background(
                                        Color(0xFF1C3452),
                                        RoundedCornerShape(16.dp)
                                    )
                                    .align(Alignment.CenterHorizontally),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Default.Album,
                                    contentDescription = null,
                                    tint = Blue,
                                    modifier = Modifier.size(52.dp)
                                )
                            }

                            Spacer(Modifier.height(12.dp))

                            Text(
                                "Bluetooth Müzik",
                                color = White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                "Telefon bağlantısı bekleniyor",
                                color = Muted,
                                fontSize = 12.sp
                            )
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            IconButton(onClick = {}) {
                                Icon(
                                    Icons.Default.SkipPrevious,
                                    null,
                                    tint = White,
                                    modifier = Modifier.size(30.dp)
                                )
                            }

                            IconButton(
                                onClick = { playing = !playing },
                                modifier = Modifier
                                    .size(52.dp)
                                    .background(Blue, RoundedCornerShape(50))
                            ) {
                                Icon(
                                    if (playing) Icons.Default.Pause
                                    else Icons.Default.PlayArrow,
                                    null,
                                    tint = Background,
                                    modifier = Modifier.size(32.dp)
                                )
                            }

                            IconButton(onClick = {}) {
                                Icon(
                                    Icons.Default.SkipNext,
                                    null,
                                    tint = White,
                                    modifier = Modifier.size(30.dp)
                                )
                            }
                        }
                    }
                }

                // ORTA: SAAT VE PEUGEOT
                Column(
                    modifier = Modifier
                        .weight(0.95f)
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        currentTime,
                        color = White,
                        fontSize = 68.sp,
                        fontWeight = FontWeight.Light
                    )

                    Text(
                        currentDate.replaceFirstChar {
                            if (it.isLowerCase()) it.titlecase(Locale("tr", "TR"))
                            else it.toString()
                        },
                        color = LightBlue,
                        fontSize = 14.sp
                    )

                    Spacer(Modifier.height(25.dp))

                    Text(
                        "PEUGEOT",
                        color = White,
                        fontSize = 27.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 5.sp
                    )

                    Spacer(Modifier.height(5.dp))

                    Text(
                        "DRIVE YOUR WORLD",
                        color = Muted,
                        fontSize = 9.sp,
                        letterSpacing = 3.sp
                    )

                    Spacer(Modifier.height(18.dp))

                    Box(
                        modifier = Modifier
                            .size(5.dp)
                            .background(Blue, RoundedCornerShape(50))
                    )
                }

                // SAG: HARITA KARTI
                NeonCard(
                    modifier = Modifier
                        .weight(1.05f)
                        .fillMaxHeight()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Map,
                                contentDescription = null,
                                tint = Blue
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                "NAVİGASYON",
                                color = LightBlue,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f)
                                .padding(vertical = 12.dp)
                                .background(
                                    Color(0xFF172941),
                                    RoundedCornerShape(14.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Icon(
                                    Icons.Default.LocationOn,
                                    contentDescription = null,
                                    tint = Blue,
                                    modifier = Modifier.size(48.dp)
                                )
                                Text(
                                    "Google Maps",
                                    color = White,
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    "Yolculuğa hazır",
                                    color = Muted,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Button(
                            onClick = {
                                val intent = Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://www.google.com/maps")
                                )
                                context.startActivity(intent)
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Blue,
                                contentColor = Background
                            ),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Navigation, null)
                            Spacer(Modifier.width(8.dp))
                            Text("HARİTAYI AÇ", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            // ALT MENÜ
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(66.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MenuButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Apps,
                    title = "UYGULAMALAR",
                    onClick = {}
                )
                MenuButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.DirectionsCar,
                    title = "ARAÇ BİLGİLERİ",
                    onClick = {}
                )
                MenuButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Phone,
                    title = "TELEFON",
                    onClick = {
                        val intent = Intent(Intent.ACTION_DIAL)
                        context.startActivity(intent)
                    }
                )
                MenuButton(
                    modifier = Modifier.weight(1f),
                    icon = Icons.Default.Settings,
                    title = "AYARLAR",
                    onClick = {
                        val intent = Intent(
                            android.provider.Settings.ACTION_SETTINGS
                        )
                        context.startActivity(intent)
                    }
                )
            }
        }
    }
}

@Composable
fun NeonCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = modifier
            .background(CardColor, RoundedCornerShape(20.dp))
            .border(
                1.dp,
                Color(0xFF21466A),
                RoundedCornerShape(20.dp)
            ),
        content = content
    )
}

@Composable
fun MenuButton(
    modifier: Modifier = Modifier,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxHeight()
            .border(
                1.dp,
                Color(0xFF21466A),
                RoundedCornerShape(13.dp)
            ),
        color = CardColor,
        shape = RoundedCornerShape(13.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Blue,
                modifier = Modifier.size(22.dp)
            )
            Spacer(Modifier.width(8.dp))
            Text(
                title,
                color = White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}
