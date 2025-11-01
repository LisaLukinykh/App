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
import androidx.compose.ui.draw.alpha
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
fun UserProfileScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF101622)
    val primaryColor = Color(0xFF00FFFF)
    val secondaryColor = Color(0xFFFF00FF)
    val textColor = Color.White
    val textSecondary = Color(0xFFA8B2D1)
    val borderColor = Color(0xFF3b4354)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile", fontWeight = FontWeight.Bold) },
                actions = { IconButton(onClick = {}) { Icon(Icons.Default.Settings, contentDescription = "Settings", tint = textSecondary) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = backgroundColor, titleContentColor = textColor)
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            item { ProfileHeader(primaryColor) }
            item { WalletBalance(primaryColor) }
            item { GameStats(primaryColor) }
            item { Achievements(primaryColor, secondaryColor, borderColor) }
            item { MoreOptions(primaryColor, surfaceColor, borderColor, textColor, textSecondary) }
        }
    }
}

@Composable
fun ProfileHeader(primaryColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(vertical = 16.dp)) {
        Box {
            Image(
                painter = painterResource(id = R.drawable.sample_avatar),
                contentDescription = "Avatar",
                modifier = Modifier.size(112.dp).clip(CircleShape).border(4.dp, primaryColor, CircleShape),
                contentScale = ContentScale.Crop
            )
            IconButton(
                onClick = {},
                modifier = Modifier.align(Alignment.BottomEnd).background(primaryColor, CircleShape).size(32.dp)
            ) {
                Icon(Icons.Default.Edit, contentDescription = "Edit", tint = Color.Black)
            }
        }
        Spacer(Modifier.height(8.dp))
        Text("CyberNinja_77", fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color.White)
        Text("Joined May 2024", fontSize = 12.sp, color = Color(0xFFA8B2D1))
    }
}

@Composable
fun WalletBalance(primaryColor: Color) {
    Column(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFF101622)).border(1.dp, Color(0xFF3b4354), RoundedCornerShape(12.dp)).padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Wallet Balance", fontSize = 12.sp, color = Color(0xFFA8B2D1), letterSpacing = 1.sp)
        Text("$1,250.00", fontSize = 36.sp, fontWeight = FontWeight.Bold, color = primaryColor)
        Spacer(Modifier.height(8.dp))
        Button(onClick = {}, colors = ButtonDefaults.buttonColors(containerColor = primaryColor.copy(alpha=0.2f))) {
            Text("Go to Wallet", color = primaryColor, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun GameStats(primaryColor: Color) {
    Column(Modifier.fillMaxWidth().padding(vertical = 16.dp)) {
        Text("Game Statistics", fontSize = 12.sp, color = Color(0xFFA8B2D1), letterSpacing = 1.sp)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatChip("Total Wins", "128", primaryColor, Modifier.weight(1f))
            StatChip("Highest Score", "98", primaryColor, Modifier.weight(1f))
            StatChip("Total Clicks", "15.2k", primaryColor, Modifier.weight(1f))
        }
    }
}
@Composable
fun StatChip(title: String, value: String, valueColor: Color, modifier: Modifier = Modifier) {
    Column(
        modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFF101622)).border(1.dp, Color(0xFF3b4354), RoundedCornerShape(12.dp)).padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(value, fontSize = 22.sp, fontWeight = FontWeight.Bold, color = valueColor)
        Text(title, fontSize = 10.sp, color = Color(0xFFA8B2D1))
    }
}

@Composable
fun Achievements(primaryColor: Color, secondaryColor: Color, borderColor: Color) {
     Column(Modifier.fillMaxWidth().padding(vertical = 16.dp)) {
        Text("Achievements", fontSize = 12.sp, color = Color(0xFFA8B2D1), letterSpacing = 1.sp)
        Spacer(Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.SpaceAround, modifier = Modifier.fillMaxWidth()) {
            Achievement(Icons.Default.MilitaryTech, "First Win", primaryColor, true)
            Achievement(Icons.Default.LocalFireDepartment, "Hot Streak", secondaryColor, true)
            Achievement(Icons.Default.EmojiEvents, "Top 10", Color(0xFFA8B2D1), false)
            Achievement(Icons.Default.Diamond, "Click Master", Color(0xFFA8B2D1), false)
        }
    }
}

@Composable
fun Achievement(icon: androidx.compose.ui.graphics.vector.ImageVector, name: String, color: Color, achieved: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier.size(64.dp).clip(CircleShape).background(Color(0xFF101622)).border(2.dp, if(achieved) color.copy(alpha=0.5f) else Color(0xFF3b4354), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = name, tint = color, modifier = Modifier.size(32.dp).alpha(if(achieved) 1f else 0.5f))
        }
        Text(name, fontSize = 10.sp, color = if(achieved) Color.White else Color(0xFFA8B2D1).copy(alpha=0.5f), modifier = Modifier.padding(top=4.dp))
    }
}

@Composable
fun MoreOptions(primaryColor: Color, surfaceColor: Color, borderColor: Color, textColor: Color, textSecondary: Color) {
     Column(Modifier.fillMaxWidth().padding(vertical = 16.dp)) {
        Text("More", fontSize = 12.sp, color = textSecondary, letterSpacing = 1.sp)
        Spacer(Modifier.height(8.dp))
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            MoreOptionItem("Transaction History", Icons.Default.ReceiptLong, primaryColor, surfaceColor, borderColor, textColor)
            MoreOptionItem("Leaderboard Position", Icons.Default.Leaderboard, primaryColor, surfaceColor, borderColor, textColor)
            MoreOptionItem("Edit Profile Details", Icons.Default.ManageAccounts, primaryColor, surfaceColor, borderColor, textColor)
             MoreOptionItem("Reset to Default Avatar", Icons.Default.Autorenew, primaryColor, surfaceColor, borderColor, textColor)
        }
    }
}

@Composable
fun MoreOptionItem(text: String, icon: androidx.compose.ui.graphics.vector.ImageVector, primaryColor: Color, surfaceColor: Color, borderColor: Color, textColor: Color) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(8.dp)).background(surfaceColor).border(1.dp, borderColor, RoundedCornerShape(8.dp)).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(icon, contentDescription = null, tint = primaryColor)
        Spacer(Modifier.width(16.dp))
        Text(text, color = textColor, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, contentDescription = "Navigate", tint = Color(0xFFA8B2D1))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun UserProfileScreenPreview() {
    UserProfileScreen()
}
