package com.example.ttlotto.ui.features

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ttlotto.R

@Composable
fun WinnerScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val primaryColor = Color(0xFF00FFFF)
    val accentGold = Color(0xFFFFD700)
    val textPrimary = Color(0xFFE6F1FF)
    val textSecondary = Color(0xFF9ca6ba)
    val surfaceDark = Color(0xFF001C3D)

    Surface(color = backgroundColor, modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            item {
                Text("WINNER!", color = primaryColor, fontSize = 48.sp, fontWeight = FontWeight.Bold)
                Text("Congratulations", color = textSecondary, fontSize = 18.sp)
                Spacer(Modifier.height(24.dp))
                Box {
                    Image(
                        painter = painterResource(id = R.drawable.sample_avatar),
                        contentDescription = "Avatar",
                        modifier = Modifier.size(112.dp).clip(CircleShape).border(4.dp, surfaceDark, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Icon(
                        Icons.Default.MilitaryTech, contentDescription = null, tint = accentGold,
                        modifier = Modifier.align(Alignment.BottomEnd).background(surfaceDark, CircleShape).border(2.dp, surfaceDark, CircleShape).padding(4.dp)
                    )
                }
                Spacer(Modifier.height(8.dp))
                Text("CyberJoker88", color = textPrimary, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(24.dp))
                Text("You won", color = textSecondary)
                Text("€100", color = accentGold, fontSize = 60.sp, fontWeight = FontWeight.Bold)
                Text("with the 100th click", color = textSecondary, fontSize = 12.sp)
                Spacer(Modifier.height(24.dp))
                Text("Next game starts in", color = textSecondary)
                Text("00:09", color = primaryColor, fontSize = 40.sp, fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(24.dp))
                LastWinners(surfaceDark, textPrimary, accentGold)
                Spacer(Modifier.height(24.dp))
                ActionButtons(primaryColor, backgroundColor, textSecondary)
            }
        }
    }
}

@Composable
fun LastWinners(surfaceDark: Color, textPrimary: Color, accentGold: Color) {
    Column(
        modifier = Modifier.fillMaxWidth(0.9f).clip(RoundedCornerShape(12.dp)).background(surfaceDark.copy(alpha=0.5f)).padding(16.dp)
    ) {
        Text("Last Winners", color = Color(0xFF9ca6ba), modifier = Modifier.align(Alignment.CenterHorizontally))
        Spacer(Modifier.height(8.dp))
        // Simplified list
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("PixelPioneer", color = textPrimary)
            Text("€100", color = accentGold, fontWeight = FontWeight.SemiBold)
        }
        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
            Text("GlitchGamer", color = textPrimary.copy(alpha=0.7f))
            Text("€100", color = accentGold.copy(alpha=0.7f), fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun ActionButtons(primaryColor: Color, backgroundColor: Color, textSecondary: Color) {
    Column(modifier = Modifier.fillMaxWidth(0.9f), horizontalAlignment = Alignment.CenterHorizontally) {
        Button(
            onClick = {},
            modifier = Modifier.fillMaxWidth().height(50.dp),
            colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
        ) {
            Icon(Icons.Default.PlayCircle, contentDescription = null)
            Spacer(Modifier.width(8.dp))
            Text("Start Next Game", color = backgroundColor, fontWeight = FontWeight.Bold)
        }
        Spacer(Modifier.height(16.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(
                onClick = {}, modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = textSecondary.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, textSecondary.copy(alpha=0.3f))
            ) {
                Icon(Icons.Default.Hub, contentDescription = null, tint = textSecondary)
                Spacer(Modifier.width(8.dp))
                Text("Lobby", color = textSecondary)
            }
            Button(
                onClick = {}, modifier = Modifier.weight(1f),
                colors = ButtonDefaults.buttonColors(containerColor = textSecondary.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, textSecondary.copy(alpha=0.3f))
            ) {
                Icon(Icons.Default.Share, contentDescription = null, tint = textSecondary)
                Spacer(Modifier.width(8.dp))
                Text("Share", color = textSecondary)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun WinnerScreenPreview() {
    WinnerScreen()
}
