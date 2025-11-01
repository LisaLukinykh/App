package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ttlotto.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginAndRegistrationScreen() {
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF101622)
    val primaryColor = Color(0xFF00FFFF)
    val textColor = Color.White
    val mutedTextColor = Color(0xFF9ca6ba)
    val borderColor = Color(0xFF3b4354)
    var selectedTab by remember { mutableStateOf(0) }

    Surface(color = backgroundColor, modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize().padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("TT-Lotto", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = textColor)
            Spacer(Modifier.height(32.dp))
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = surfaceColor.copy(alpha=0.5f),
                contentColor = primaryColor,
                indicator = {},
                divider = {}
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    modifier = if (selectedTab == 0) Modifier.background(primaryColor.copy(alpha = 0.1f)) else Modifier,
                    text = { Text("Login", color = if(selectedTab == 0) primaryColor else mutedTextColor) }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    modifier = if (selectedTab == 1) Modifier.background(primaryColor.copy(alpha = 0.1f)) else Modifier,
                    text = { Text("Register", color = if(selectedTab == 1) primaryColor else mutedTextColor) }
                )
            }
            Spacer(Modifier.height(24.dp))
            OutlinedTextField(
                value = "", onValueChange = {},
                label = { Text("Email / Username") },
                leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = mutedTextColor) },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = surfaceColor, unfocusedContainerColor = surfaceColor,
                    focusedIndicatorColor = primaryColor, unfocusedIndicatorColor = borderColor
                )
            )
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(
                value = "", onValueChange = {},
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = mutedTextColor) },
                trailingIcon = { Icon(Icons.Default.VisibilityOff, contentDescription = null, tint = mutedTextColor) },
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = surfaceColor, unfocusedContainerColor = surfaceColor,
                    focusedIndicatorColor = primaryColor, unfocusedIndicatorColor = borderColor
                )
            )
            TextButton(onClick = {}, modifier = Modifier.align(Alignment.End)) { Text("Forgot Password?", color = primaryColor) }
            Spacer(Modifier.height(16.dp))
            Button(onClick = {}, modifier = Modifier.fillMaxWidth().height(50.dp), colors = ButtonDefaults.buttonColors(containerColor = primaryColor)) {
                Text("Sign In", color = backgroundColor, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(24.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Divider(color = borderColor, thickness = 1.dp, modifier = Modifier.weight(1f))
                Text("Or continue with", color = mutedTextColor, modifier = Modifier.padding(horizontal = 8.dp))
                Divider(color = borderColor, thickness = 1.dp, modifier = Modifier.weight(1f))
            }
            Spacer(Modifier.height(24.dp))
            SocialButton(text = "Continue with Google", icon = R.drawable.sample_avatar, surfaceColor, borderColor, textColor)
            Spacer(Modifier.height(16.dp))
            SocialButton(text = "Continue with Apple", icon = R.drawable.sample_avatar, surfaceColor, borderColor, textColor)
        }
    }
}

@Composable
fun SocialButton(text: String, icon: Int, surfaceColor: Color, borderColor: Color, textColor: Color) {
    Button(
        onClick = {},
        modifier = Modifier.fillMaxWidth().height(50.dp),
        colors = ButtonDefaults.buttonColors(containerColor = surfaceColor),
        border = BorderStroke(1.dp, borderColor)
    ) {
        Icon(painter = painterResource(id = icon), contentDescription = null, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(12.dp))
        Text(text, color = textColor)
    }
}

@Preview(showBackground = true)
@Composable
fun LoginAndRegistrationScreenPreview() {
    LoginAndRegistrationScreen()
}
