package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.accompanist.pager.*

@OptIn(ExperimentalPagerApi::class)
@Composable
fun OnboardingScreen() {
    val pagerState = rememberPagerState()
    val onboardingPages = listOf(
        OnboardingPageData("Welcome to TT-Lotto", "The world's first real-time, multiplayer lottery experience.", Icons.Default.Hub),
        OnboardingPageData("Play Live, Win Together", "Experience the thrill of real-time game draws. Compete against thousands of players live and share the victory.", Icons.Default.Hub),
        OnboardingPageData("Instant Payouts, Secure Wins", "Enjoy instant withdrawals and peace of mind with our secure, blockchain-powered platform.", Icons.Default.Hub)
    )

    Surface(color = Color(0xFF0A192F), modifier = Modifier.fillMaxSize()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxHeight()) {
            TextButton(onClick = { /* Handle Skip */ }, modifier = Modifier.align(Alignment.End).padding(16.dp)) {
                Text("Skip", color = Color.White.copy(alpha=0.7f))
            }

            HorizontalPager(
                count = onboardingPages.size,
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                OnboardingPage(onboardingPages[page])
            }

            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(bottom=32.dp)) {
                HorizontalPagerIndicator(
                    pagerState = pagerState,
                    activeColor = Color(0xFF00FFFF),
                    inactiveColor = Color.White.copy(alpha = 0.2f)
                )
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = { /* Handle Next/Play */ },
                    modifier = Modifier.fillMaxWidth(0.8f).height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF00FFFF))
                ) {
                    Text(if (pagerState.currentPage == onboardingPages.size - 1) "Let's Play!" else "Next", color = Color(0xFF0A192F), fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

data class OnboardingPageData(val title: String, val description: String, val icon: androidx.compose.ui.graphics.vector.ImageVector)

@Composable
fun OnboardingPage(page: OnboardingPageData) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize().padding(horizontal = 32.dp)
    ) {
        Icon(page.icon, contentDescription = null, tint = Color(0xFF00FFFF), modifier = Modifier.size(120.dp))
        Spacer(Modifier.height(48.dp))
        Text(page.title, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Text(page.description, fontSize = 16.sp, color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center)
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingScreenPreview() {
    OnboardingScreen()
}
