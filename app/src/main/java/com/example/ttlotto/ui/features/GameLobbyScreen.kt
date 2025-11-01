package com.example.ttlotto.ui.features

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameLobbyScreen() {
    val primaryColor = Color(0xFF00FFFF)
    val backgroundColor = Color(0xFF0A192F)
    val surfaceDark = Color(0xFF101622)
    val textLight = Color.White
    val textSecondary = Color(0xFFA8B2D1)
    val borderColor = Color(0xFF3b4354)
    val redColor = Color(0xFFFF5050)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("TT-Lotto", fontWeight = FontWeight.Bold) },
                actions = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("$1,250", fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(4.dp))
                        Icon(Icons.Default.AccountBalanceWallet, contentDescription = "Wallet")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor.copy(alpha = 0.8f),
                    titleContentColor = textLight,
                    actionIconContentColor = textSecondary
                )
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = surfaceDark.copy(alpha = 0.8f), contentColor = textSecondary) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                    IconButton(onClick = { /*TODO*/ }) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Default.Home, contentDescription = "Home"); Text("Home", fontSize = 10.sp) } }
                    IconButton(onClick = { /*TODO*/ }) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Default.History, contentDescription = "History"); Text("History", fontSize = 10.sp) } }
                    IconButton(onClick = { /*TODO*/ }) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Default.Leaderboard, contentDescription = "Leaders"); Text("Leaders", fontSize = 10.sp) } }
                    IconButton(onClick = { /*TODO*/ }) { Column(horizontalAlignment = Alignment.CenterHorizontally) { Icon(Icons.Default.Person, contentDescription = "Profile"); Text("Profile", fontSize = 10.sp) } }
                }
            }
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(Modifier.height(24.dp))
            Text("Total Prize Money Awarded", fontSize = 10.sp, color = textSecondary, letterSpacing = 1.5.sp)
            Text("€1,345,678", fontSize = 20.sp, color = primaryColor, fontWeight = FontWeight.Bold)

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(vertical = 16.dp)) {
                Box(modifier = Modifier.size(8.dp).background(Color.Green, CircleShape))
                Spacer(Modifier.width(8.dp))
                Text("21 Players Currently Active", fontSize = 12.sp, color = primaryColor)
            }


            Text("Global Counter", fontSize = 14.sp, color = textSecondary, letterSpacing = 1.5.sp)
            Text("96", fontSize = 80.sp, fontWeight = FontWeight.Bold, color = textLight)

            LinearProgressIndicator(progress = 0.96f, color = redColor, trackColor = surfaceDark, modifier = Modifier.fillMaxWidth(0.8f).height(16.dp).clip(CircleShape))


            Spacer(Modifier.weight(1f))
            PlayButton(primaryColor)
            Spacer(Modifier.weight(1f))

            Row(Modifier.fillMaxWidth(0.9f), horizontalArrangement = Arrangement.SpaceAround) {
                InfoChip("Prize Pool", "€100", primaryColor, surfaceDark, borderColor)
                InfoChip("Clicks Remaining", "4", redColor, surfaceDark, redColor.copy(alpha = 0.5f))
            }

            Spacer(Modifier.height(24.dp))
            // Live Activity Feed would go here
        }
    }
}

@Composable
fun PlayButton(color: Color) {
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1250, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    Button(
        onClick = {},
        modifier = Modifier
            .size(200.dp)
            .shadow(elevation = 20.dp, shape = CircleShape, ambientColor = color)
            .graphicsLayer(scaleX = scale, scaleY = scale),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = color)
    ) {
        Text("Click to Play", color = Color(0xFF0A192F), fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun InfoChip(title: String, value: String, valueColor: Color, backgroundColor: Color, borderColor: Color) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(1.dp, borderColor, RoundedCornerShape(12.dp))
            .padding(vertical = 16.dp, horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(title, color = Color(0xFFA8B2D1), fontSize = 12.sp, fontWeight = FontWeight.Medium, letterSpacing = 1.sp)
        Text(value, color = valueColor, fontSize = 28.sp, fontWeight = FontWeight.Bold)
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun GameLobbyScreenPreview() {
    GameLobbyScreen()
}
