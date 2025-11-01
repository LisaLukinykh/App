package com.example.ttlotto.ui.features

import androidx.compose.animation.core.*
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GamePlayScreen() {
    val primaryColor = Color(0xFF64FFDA)
    val backgroundColor = Color(0xFF0A192F)
    val slateGrey = Color(0xFF8892B0)
    val primaryDark = Color(0xFF1d3a35)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = { /* Handle close */ }) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = slateGrey)
                    }
                },
                actions = {
                    Text("€150.00", color = slateGrey, fontWeight = FontWeight.Bold)
                    IconButton(onClick = { /* Handle info */ }) {
                        Icon(Icons.Default.Info, contentDescription = "Info", tint = slateGrey)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier.padding(paddingValues).fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.weight(0.5f))
            Text("Prize Pool", color = primaryColor.copy(alpha = 0.8f), fontSize = 12.sp, letterSpacing = 2.sp)
            Text("€100", color = primaryColor, fontSize = 60.sp, fontWeight = FontWeight.Bold)

            Spacer(Modifier.height(32.dp))

            Text("Global Counter", color = slateGrey, fontSize = 12.sp, letterSpacing = 2.sp)
            Text("97", color = Color(0xFFFF6464), fontSize = 100.sp, fontWeight = FontWeight.Bold)
            Row {
                Box(modifier = Modifier.size(8.dp).background(Color.Green, CircleShape))
                Spacer(Modifier.width(8.dp))
                Text("42 players currently active", color = slateGrey)
            }


            Spacer(Modifier.weight(1f))
            PlayButton(primaryColor, primaryDark)
            Text("Cost per click: €2", color = slateGrey, modifier = Modifier.padding(top=8.dp))

            Spacer(Modifier.weight(1f))

            LastClickInfo(slateGrey)
            Spacer(Modifier.height(16.dp))
            Chat(primaryColor, slateGrey, backgroundColor)
        }
    }
}

@Composable
private fun PlayButton(color: Color, backgroundColor: Color) {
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
            .size(180.dp)
            .shadow(elevation = 30.dp, shape = CircleShape, ambientColor = color.copy(alpha=0.5f))
            .graphicsLayer(scaleX = scale, scaleY = scale)
            .border(4.dp, color, CircleShape),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)
    ) {
        Text("Click to Play", color = color, fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun LastClickInfo(slateGrey: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
            .padding(16.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text("Your Last Click", color = slateGrey, fontSize = 12.sp)
            Text("88", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        Divider(modifier = Modifier.width(1.dp).height(40.dp), color = Color.White.copy(alpha = 0.1f))
        Column(horizontalAlignment = Alignment.End) {
            Text("Live Clicks", color = slateGrey, fontSize = 12.sp)
            Text("96", color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun Chat(primaryColor: Color, slateGrey: Color, backgroundColor: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.9f)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
            .padding(12.dp)
    ) {
        LazyColumn(modifier = Modifier.height(100.dp)) {
            // Add chat messages
        }
        Row(
            modifier = Modifier.padding(top = 8.dp).border(Top = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))).padding(top=8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("Type a message...", color = slateGrey.copy(alpha = 0.6f)) },
                modifier = Modifier.weight(1f),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.White
                )
            )
            IconButton(
                onClick = { /* Handle send */ },
                modifier = Modifier.background(primaryColor.copy(alpha = 0.2f), CircleShape)
            ) {
                Icon(Icons.Default.Send, contentDescription = "Send", tint = primaryColor)
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun GamePlayScreenPreview() {
    GamePlayScreen()
}
