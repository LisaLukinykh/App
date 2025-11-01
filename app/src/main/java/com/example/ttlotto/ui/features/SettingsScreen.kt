package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.border
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF172A45)
    val textPrimaryColor = Color(0xFFE6F1FF)
    val textSecondaryColor = Color(0xFF8892B0)
    val primaryColor = Color(0xFF64FFDA)
    val dangerColor = Color(0xFFEF4444)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center, fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = {}) { Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = textSecondaryColor) } },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = backgroundColor, titleContentColor = textPrimaryColor)
            )
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        LazyColumn(modifier = Modifier.padding(paddingValues).padding(horizontal = 16.dp)) {
            item {
                SettingsGroup("THEME", listOf(
                    { AppearanceSetting(primaryColor, surfaceColor, backgroundColor) },
                    { AccentColorSetting(primaryColor, surfaceColor) }
                ))
            }
            item {
                SettingsGroup("GENERAL", listOf(
                    { NotificationSetting(primaryColor) },
                    { HelpAndSupportSetting() },
                    { AboutUsSetting() }
                ))
            }
            item {
                SettingsGroup("ACCOUNT", listOf(
                    { ManageAccountSetting() },
                    { SecuritySetting() }
                ))
            }
            item {
                Button(
                    onClick = { /* Handle logout */ },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = dangerColor.copy(alpha = 0.1f))
                ) {
                    Icon(Icons.Default.Logout, contentDescription = null, tint = dangerColor)
                    Spacer(Modifier.width(8.dp))
                    Text("Logout", color = dangerColor, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun SettingsGroup(title: String, content: List<@Composable () -> Unit>) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(title, color = Color(0xFF8892B0), fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(bottom = 8.dp))
        Column(modifier = Modifier.clip(RoundedCornerShape(12.dp)).background(Color(0xFF172A45))) {
            content.forEach { it() }
        }
    }
}

@Composable
fun AppearanceSetting(primaryColor: Color, surfaceColor: Color, backgroundColor: Color) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Contrast, contentDescription = null, tint = primaryColor, modifier = Modifier.background(primaryColor.copy(alpha=0.2f), CircleShape).padding(8.dp))
            Spacer(Modifier.width(12.dp))
            Text("Appearance", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {}, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = backgroundColor)) { Text("Light", color=Color(0xFF8892B0)) }
            Button(onClick = {}, modifier = Modifier.weight(1f), colors = ButtonDefaults.buttonColors(containerColor = primaryColor)) { Text("Dark", color=backgroundColor, fontWeight = FontWeight.Bold) }
        }
    }
}

@Composable
fun AccentColorSetting(primaryColor: Color, surfaceColor: Color) {
    Column(modifier = Modifier.padding(16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Palette, contentDescription = null, tint = primaryColor, modifier = Modifier.background(primaryColor.copy(alpha=0.2f), CircleShape).padding(8.dp))
            Spacer(Modifier.width(12.dp))
            Text("Accent Color", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium)
        }
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Box(modifier = Modifier.size(32.dp).background(primaryColor, CircleShape).border(2.dp, primaryColor, CircleShape))
            Box(modifier = Modifier.size(32.dp).background(Color(0xFFF472B6), CircleShape))
            Box(modifier = Modifier.size(32.dp).background(Color(0xFF60A5FA), CircleShape))
            Box(modifier = Modifier.size(32.dp).background(Color(0xFFFBBF24), CircleShape))
        }
    }
}

@Composable
fun NotificationSetting(primaryColor: Color) {
    val isChecked = remember { mutableStateOf(true) }
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(Icons.Default.Notifications, contentDescription = null, tint = primaryColor, modifier = Modifier.background(primaryColor.copy(alpha=0.2f), CircleShape).padding(8.dp))
        Spacer(Modifier.width(12.dp))
        Text("Notifications", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Switch(checked = isChecked.value, onCheckedChange = { isChecked.value = it }, colors = SwitchDefaults.colors(checkedThumbColor = primaryColor))
    }
}
@Composable
fun HelpAndSupportSetting() {
     Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(Icons.Default.HelpOutline, contentDescription = null, tint = Color(0xFF64FFDA), modifier = Modifier.background(Color(0xFF64FFDA).copy(alpha=0.2f), CircleShape).padding(8.dp))
        Spacer(Modifier.width(12.dp))
        Text("Help & Support", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForwardIos, contentDescription = "Navigate", tint = Color(0xFF8892B0))
    }
}

@Composable
fun AboutUsSetting() {
    // Simplified version
     Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(Icons.Default.Info, contentDescription = null, tint = Color(0xFF64FFDA), modifier = Modifier.background(Color(0xFF64FFDA).copy(alpha=0.2f), CircleShape).padding(8.dp))
        Spacer(Modifier.width(12.dp))
        Text("About Us", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
    }
}
@Composable
fun ManageAccountSetting() {
     Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(Icons.Default.ManageAccounts, contentDescription = null, tint = Color(0xFF64FFDA), modifier = Modifier.background(Color(0xFF64FFDA).copy(alpha=0.2f), CircleShape).padding(8.dp))
        Spacer(Modifier.width(12.dp))
        Text("Manage Account", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForwardIos, contentDescription = "Navigate", tint = Color(0xFF8892B0))
    }
}
@Composable
fun SecuritySetting() {
     Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
        Icon(Icons.Default.Security, contentDescription = null, tint = Color(0xFF64FFDA), modifier = Modifier.background(Color(0xFF64FFDA).copy(alpha=0.2f), CircleShape).padding(8.dp))
        Spacer(Modifier.width(12.dp))
        Text("Security", color = Color(0xFFE6F1FF), fontWeight = FontWeight.Medium, modifier = Modifier.weight(1f))
        Icon(Icons.Default.ArrowForwardIos, contentDescription = "Navigate", tint = Color(0xFF8892B0))
    }
}
@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun SettingsScreenPreview() {
    SettingsScreen()
}
