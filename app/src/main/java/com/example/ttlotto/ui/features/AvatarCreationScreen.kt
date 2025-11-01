package com.example.ttlotto.ui.features

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ttlotto.R
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AvatarCreationScreen() {
    val primaryColor = Color(0xFF00FFFF)
    val backgroundColor = Color(0xFF0A192F)
    val secondaryColor = Color(0xFFFF00FF)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Create Your Avatar", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { /* Handle replay */ }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Replay")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = backgroundColor.copy(alpha = 0.8f),
                modifier = Modifier.border(width = 1.dp, color = Color.White.copy(alpha = 0.1f))
            ) {
                Button(
                    onClick = { /* Handle save avatar */ },
                    colors = ButtonDefaults.buttonColors(containerColor = primaryColor),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                ) {
                    Text("Save Avatar", color = backgroundColor, fontWeight = FontWeight.Bold)
                }
            }
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(2f / 3f)
                    .clip(RoundedCornerShape(16.dp))
                    .border(1.dp, primaryColor.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
            ) {
                Image(
                    painter = painterResource(id = R.drawable.sample_avatar), // Replace with a placeholder
                    contentDescription = "Avatar Preview",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .background(backgroundColor.copy(alpha = 0.5f), RoundedCornerShape(50))
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { /* Handle undo */ }) {
                        Icon(Icons.Default.Undo, contentDescription = "Undo", tint = Color.White)
                    }
                    IconButton(onClick = { /* Handle redo */ }) {
                        Icon(Icons.Default.Redo, contentDescription = "Redo", tint = Color.White)
                    }
                    Divider(
                        modifier = Modifier
                            .height(24.dp)
                            .width(1.dp), color = Color.White.copy(alpha = 0.2f)
                    )
                    IconButton(onClick = { /* Handle randomize */ }) {
                        Icon(Icons.Default.Casino, contentDescription = "Randomize", tint = Color.White)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Column {
                TabRow(
                    selectedTabIndex = 1,
                    containerColor = backgroundColor,
                    contentColor = primaryColor,
                    indicator = { tabPositions ->
                        TabRowDefaults.Indicator(
                            Modifier.tabIndicatorOffset(tabPositions[1]),
                            color = primaryColor
                        )
                    }
                ) {
                    Tab(selected = false, onClick = { }, text = { Text("Head") })
                    Tab(selected = true, onClick = { }, text = { Text("Apparel") })
                    Tab(selected = false, onClick = { }, text = { Text("Accessories") })
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Clothing Color", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                    Spacer(modifier = Modifier.weight(1f))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Box(modifier = Modifier.size(24.dp).background(Color.White, CircleShape).border(2.dp, primaryColor, CircleShape))
                        Box(modifier = Modifier.size(24.dp).background(Color(0xFF333333), CircleShape))
                         Box(modifier = Modifier.size(24.dp).background(Color(0xFF3B82F6), CircleShape))
                         Box(modifier = Modifier.size(24.dp).background(Color(0xFF22C55E), CircleShape))
                         Box(modifier = Modifier.size(24.dp).background(Color(0xFFEF4444), CircleShape))
                        Box(
                            modifier = Modifier
                                .size(24.dp)
                                .background(
                                    brush = Brush.verticalGradient(
                                        colors = listOf(primaryColor, secondaryColor)
                                    ), CircleShape
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                   Box(modifier = Modifier.weight(1f).aspectRatio(1f).background(Color.White.copy(alpha=0.1f), RoundedCornerShape(12.dp)).border(2.dp, primaryColor, RoundedCornerShape(12.dp)))
                   Box(modifier = Modifier.weight(1f).aspectRatio(1f).background(Color.White.copy(alpha=0.1f), RoundedCornerShape(12.dp)))
                   Box(modifier = Modifier.weight(1f).aspectRatio(1f).background(Color.White.copy(alpha=0.1f), RoundedCornerShape(12.dp)))
                   Box(modifier = Modifier.weight(1f).aspectRatio(1f).background(Color.White.copy(alpha=0.1f), RoundedCornerShape(12.dp)))
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun AvatarCreationScreenPreview() {
    AvatarCreationScreen()
}
