package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TutorialScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val componentDark = Color(0xFF1E3A5F)
    val primaryColor = Color(0xFF00FFFF)
    val textColor = Color.White
    val textSecondary = Color(0xFFa0aec0)

    val tutorials = listOf(
        TutorialItemData("Welcome to TT-Lotto", "0:45 | Video", Icons.Default.Celebration, true),
        TutorialItemData("The Game Interface", "5 steps | Interactive Guide", Icons.Default.GridView, true),
        TutorialItemData("How to Play: Step-by-Step", "8 steps | Interactive Guide", Icons.Default.VideogameAsset, false),
        TutorialItemData("Understanding the Counter", "1:12 | Video", Icons.Default.Timer, false),
        TutorialItemData("Winning & Prizes", "4 steps | Walkthrough", Icons.Default.EmojiEvents, false),
        TutorialItemData("Managing Your Account", "2:05 | Video", Icons.Default.AccountBalanceWallet, false)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tutorials", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = textColor) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = backgroundColor.copy(alpha = 0.8f), titleContentColor = textColor)
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            item { ProgressCard(primaryColor) }
            item {
                TextField(
                    value = "", onValueChange = {},
                    placeholder = { Text("Search tutorials...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = componentDark, unfocusedContainerColor = componentDark,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
            items(tutorials) { tutorial ->
                TutorialListItem(tutorial, componentDark, primaryColor, textColor, textSecondary)
            }
        }
    }
}

@Composable
fun ProgressCard(primaryColor: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(Color(0xFF1E3A5F))
            .padding(16.dp)
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Your Progress", fontWeight = FontWeight.Bold, color = Color.White)
            Text("2 / 6 Completed", fontWeight = FontWeight.Bold, color = primaryColor)
        }
        Spacer(Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = 2 / 6f,
            color = primaryColor,
            trackColor = Color(0xFF0A192F),
            modifier = Modifier.fillMaxWidth().height(8.dp).clip(CircleShape)
        )
    }
}

data class TutorialItemData(val title: String, val subtitle: String, val icon: androidx.compose.ui.graphics.vector.ImageVector, val isCompleted: Boolean)

@Composable
fun TutorialListItem(item: TutorialItemData, componentDark: Color, primaryColor: Color, textColor: Color, textSecondary: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(componentDark)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFF0A192F)),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, contentDescription = null, tint = primaryColor)
        }
        Spacer(Modifier.width(16.dp))
        Column(Modifier.weight(1f)) {
            Text(item.title, color = textColor, fontWeight = FontWeight.Medium)
            Text(item.subtitle, color = textSecondary, fontSize = 12.sp)
        }
        Icon(
            if (item.isCompleted) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
            contentDescription = "Status",
            tint = if (item.isCompleted) primaryColor else textSecondary
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun TutorialScreenPreview() {
    TutorialScreen()
}
