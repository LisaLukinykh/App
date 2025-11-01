package com.example.ttlotto.ui.features

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Upload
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
fun AvatarSelectionScreen() {
    val primaryColor = Color(0xFF64FFDA)
    val backgroundColor = Color(0xFF0A192F)
    val surfaceColor = Color(0xFF112240)
    val textColor = Color(0xFFCCD6F6)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Select Avatar", modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center) },
                navigationIcon = {
                    IconButton(onClick = { /* Handle back */ }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = textColor)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = backgroundColor,
                    titleContentColor = Color.White
                ),
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = backgroundColor.copy(alpha = 0.8f),
            ) {
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Button(
                        onClick = { /* Handle create custom */ },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = surfaceColor)
                    ) {
                        Text("Create Custom", color = textColor)
                    }
                    Button(
                        onClick = { /* Handle confirm */ },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = primaryColor)
                    ) {
                        Text("Confirm Selection", color = backgroundColor, fontWeight = FontWeight.Bold)
                    }
                }
            }
        },
        containerColor = backgroundColor
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .padding(horizontal = 16.dp)
        ) {
            // TODO: Add filter chips
            Spacer(modifier = Modifier.height(16.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(3),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    UploadAvatarCard(primaryColor, surfaceColor)
                }
                items(8) {
                    AvatarItem(isSelected = it == 1, primaryColor)
                }
            }
        }
    }
}

@Composable
fun UploadAvatarCard(primaryColor: Color, surfaceColor: Color) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(surfaceColor)
            .border(
                width = 1.dp,
                color = primaryColor.copy(alpha = 0.5f),
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Upload, contentDescription = "Upload", tint = primaryColor)
            Text("Upload Image", color = primaryColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
fun AvatarItem(isSelected: Boolean, primaryColor: Color) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(12.dp))
            .background(Color.Gray) // Placeholder for image
            .then(
                if (isSelected) Modifier.border(
                    width = 2.dp,
                    color = primaryColor,
                    shape = RoundedCornerShape(12.dp)
                ) else Modifier
            )
    )
}


@Preview(showBackground = true, backgroundColor = 0xFF0A192F)
@Composable
fun AvatarSelectionScreenPreview() {
    AvatarSelectionScreen()
}
