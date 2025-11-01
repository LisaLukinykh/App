package com.example.ttlotto.ui.features

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ttlotto.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderboardScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF112240)
    val textColor = Color(0xFFCCD6F6)
    val secondaryTextColor = Color(0xFF8892B0)
    val primaryColor = Color(0xFF0b50da)

    val leaderboard = listOf(
        LeaderboardItemData(4, "LuckyStrike", "$780,120", R.drawable.sample_avatar, false),
        LeaderboardItemData(5, "AcePlayer", "$650,500", R.drawable.sample_avatar, false),
        LeaderboardItemData(6, "You", "$510,000", R.drawable.sample_avatar, true),
        LeaderboardItemData(7, "JackpotJoe", "$489,300", R.drawable.sample_avatar, false),
        LeaderboardItemData(8, "FortuneFaker", "$452,000", R.drawable.sample_avatar, false)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Leaderboard", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = textColor) } },
                actions = { IconButton(onClick = {}) { Icon(Icons.Default.Share, contentDescription = "Share", tint = textColor) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = backgroundColor.copy(alpha = 0.8f), titleContentColor = textColor)
            )
        },
        bottomBar = {
            BottomAppBar(containerColor = backgroundColor.copy(alpha=0.8f)) {
                Button(onClick = {}, modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp), colors = ButtonDefaults.buttonColors(containerColor = primaryColor)) {
                    Icon(Icons.Default.EmojiEvents, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Jump to my position", fontWeight = FontWeight.Bold)
                }
            }
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            item {
                TextField(
                    value = "", onValueChange = {},
                    placeholder = { Text("Search for a player...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = surfaceColor, unfocusedContainerColor = surfaceColor,
                        focusedIndicatorColor = Color.Transparent, unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
            // TODO: Add filter tabs
            item { Spacer(Modifier.height(16.dp)) }
            item { TopPlayers(secondaryTextColor) }
            item { Spacer(Modifier.height(16.dp)) }
            items(leaderboard) { item ->
                LeaderboardItem(item, surfaceColor, textColor, primaryColor, secondaryTextColor)
            }
        }
    }
}

@Composable
fun TopPlayers(secondaryTextColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
        verticalAlignment = Alignment.Bottom,
        horizontalArrangement = Arrangement.Center
    ) {
        PlayerPodium(rank = 2, name = "SilverWinner", score = "$1,200,000", avatar = R.drawable.sample_avatar, color = Color.Gray, secondaryTextColor = secondaryTextColor, size = 80.dp)
        Spacer(Modifier.width(16.dp))
        PlayerPodium(rank = 1, name = "GoldChampion", score = "$2,500,000", avatar = R.drawable.sample_avatar, color = Color.Yellow, secondaryTextColor = secondaryTextColor, size = 100.dp)
        Spacer(Modifier.width(16.dp))
        PlayerPodium(rank = 3, name = "BronzePlayer", score = "$950,000", avatar = R.drawable.sample_avatar, color = Color(0xFFCD7F32), secondaryTextColor = secondaryTextColor, size = 80.dp)
    }
}

@Composable
fun PlayerPodium(rank: Int, name: String, score: String, avatar: Int, color: Color, secondaryTextColor: Color, size: androidx.compose.ui.unit.Dp) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(Icons.Default.WorkspacePremium, contentDescription = "Crown", tint = color, modifier = Modifier.size(32.dp))
        Image(
            painter = painterResource(id = avatar),
            contentDescription = name,
            modifier = Modifier.size(size).clip(CircleShape).border(3.dp, color, CircleShape),
            contentScale = ContentScale.Crop
        )
        Text(name, fontWeight = FontWeight.Bold, color = Color.White)
        Text(score, color = secondaryTextColor, fontSize = 12.sp)
    }
}

data class LeaderboardItemData(val rank: Int, val name: String, val score: String, val avatar: Int, val isCurrentUser: Boolean)

@Composable
fun LeaderboardItem(item: LeaderboardItemData, surfaceColor: Color, textColor: Color, primaryColor: Color, secondaryTextColor: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(if (item.isCurrentUser) primaryColor else surfaceColor)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(item.rank.toString(), color = if(item.isCurrentUser) Color.White else secondaryTextColor, fontWeight = FontWeight.Bold, modifier = Modifier.width(30.dp))
        Image(
            painter = painterResource(id = item.avatar),
            contentDescription = item.name,
            modifier = Modifier.size(40.dp).clip(CircleShape)
        )
        Spacer(Modifier.width(12.dp))
        Text(item.name, color = if(item.isCurrentUser) Color.White else textColor, fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Text(item.score, color = if(item.isCurrentUser) Color.White else Color(0xFF64FFDA), fontWeight = FontWeight.Bold)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun LeaderboardScreenPreview() {
    LeaderboardScreen()
}
