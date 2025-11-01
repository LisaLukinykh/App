package com.example.ttlotto.ui.features

import android.net.Uri
import android.widget.VideoView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.foundation.background
import androidx.compose.foundation.BorderStroke
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

@Composable
fun WelcomeScreen() {
    val accentCyan = Color(0xFF00FFFF)
    val backgroundDark = Color(0xFF0A192F)
    val textLight = Color.White.copy(alpha = 0.7f)

    Box(modifier = Modifier.fillMaxSize()) {
        AndroidView(
            factory = { context ->
                VideoView(context).apply {
                    setVideoURI(Uri.parse("https://assets.mixkit.co/videos/preview/mixkit-futuristic-long-perspective-of-a-square-tunnel-4209-large.mp4"))
                    setOnPreparedListener { it.isLooping = true }
                    start()
                }
            },
            modifier = Modifier.fillMaxSize()
        )
        Box(modifier = Modifier.fillMaxSize().background(backgroundDark.copy(alpha=0.7f)))

        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Bottom
        ) {
            Button(
                onClick = { /* Handle Login */ },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                colors = ButtonDefaults.buttonColors(containerColor = accentCyan)
            ) {
                Text("Login", color = backgroundDark, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(16.dp))
            OutlinedButton(
                onClick = { /* Handle Register */ },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                border = BorderStroke(2.dp, accentCyan.copy(alpha=0.8f))
            ) {
                Text("Register", color = accentCyan, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(16.dp))
            TextButton(onClick = { /* Handle Play as Guest */ }) {
                Text("Play as Guest", color = textLight)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen()
}
