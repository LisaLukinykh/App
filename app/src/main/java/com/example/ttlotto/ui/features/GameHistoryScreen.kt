package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Trophy
import androidx.compose.material.icons.filled.Trophy
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameHistoryScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF112240)
    val textPrimaryColor = Color(0xFFE6F1FF)
    val textSecondaryColor = Color(0xFF8892B0)
    val winColor = Color(0xFF39FF14)
    val goldColor = Color(0xFFFFD700)

    val history = listOf(
        GameHistoryItemData("WINNER!", "Oct 26, 2023, 8:15 PM", "Clicks: 152", "+ $50.00", true, winColor),
        GameHistoryItemData("Better luck next time", "Oct 25, 2023, 9:00 PM", "Clicks: 88", "$0.00", false, textSecondaryColor),
        GameHistoryItemData("Better luck next time", "Oct 24, 2023, 7:30 PM", "Clicks: 112", "$0.00", false, textSecondaryColor),
        GameHistoryItemData("WINNER!", "Oct 23, 2023, 10:05 PM", "Clicks: 210", "+ $10.00", true, goldColor)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Game History", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold) },
                actions = {
                    IconButton(onClick = { /* Handle filter */ }) {
                        Icon(Icons.Default.Tune, contentDescription = "Filter", tint = textPrimaryColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor.copy(alpha = 0.8f),
                    titleContentColor = textPrimaryColor
                )
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            // TODO: Add filter tabs
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(1.dp)) {
                items(history) { item ->
                    GameHistoryItem(item)
                }
            }
        }
    }
}

data class GameHistoryItemData(
    val title: String,
    val date: String,
    val clicks: String,
    val amount: String,
    val isWin: Boolean,
    val amountColor: Color
)

@Composable
fun GameHistoryItem(item: GameHistoryItemData) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color(0xFF0A192F))
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(item.amountColor.copy(alpha = 0.1f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                if (item.isWin) Icons.Default.Trophy else Icons.Default.Close,
                contentDescription = null,
                tint = item.amountColor
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(item.title, color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium)
            Text(item.date, color = Color(0xFF8892B0), fontSize = 12.sp)
            Text(item.clicks, color = Color(0xFF8892B0), fontSize = 12.sp)
        }
        Text(item.amount, color = item.amountColor, fontWeight = FontWeight.Bold)
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun GameHistoryScreenPreview() {
    GameHistoryScreen()
}
