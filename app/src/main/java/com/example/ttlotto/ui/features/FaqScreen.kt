package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FaqScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF112240)
    val primaryColor = Color(0xFF00BFFF)
    val textPrimaryColor = Color(0xFFE6F1FF)
    val textSecondaryColor = Color(0xFF8892B0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Frequently Asked Questions", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = textPrimaryColor)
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
            // Search Bar
            TextField(
                value = "",
                onValueChange = {},
                placeholder = { Text("What can we help you with?") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = surfaceColor,
                    unfocusedContainerColor = surfaceColor,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = textPrimaryColor,
                    unfocusedTextColor = textPrimaryColor
                )
            )
            // TODO: Add filter chips
            Spacer(modifier = Modifier.height(16.dp))
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(4) { index ->
                    FaqItem(
                        question = "How do I play TT-Lotto?",
                        answer = "To play TT-Lotto, simply select your numbers, choose the number of tickets you wish to purchase, and confirm your entry. You'll be automatically entered into the next available real-time draw.",
                        surfaceColor = surfaceColor,
                        textPrimaryColor = textPrimaryColor,
                        textSecondaryColor = textSecondaryColor
                    )
                }
            }
        }
    }
}

@Composable
fun FaqItem(question: String, answer: String, surfaceColor: Color, textPrimaryColor: Color, textSecondaryColor: Color) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(surfaceColor)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(question, color = textPrimaryColor, fontWeight = FontWeight.Medium)
            IconButton(onClick = { expanded = !expanded }) {
                Icon(
                    Icons.Default.ExpandMore,
                    contentDescription = "Expand",
                    tint = textSecondaryColor,
                    modifier = Modifier.graphicsLayer(rotationZ = if (expanded) 180f else 0f)
                )
            }
        }
        if (expanded) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(answer, color = textSecondaryColor, fontSize = 14.sp)
        }
    }
}


@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun FaqScreenPreview() {
    FaqScreen()
}
