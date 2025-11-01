package com.example.ttlotto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ttlotto.ui.features.GameLobbyScreen
import com.example.ttlotto.ui.theme.TTLottoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TTLottoTheme {
                GameLobbyScreen(
                    onPlayClicked = { /* TODO */ },
                    onHomeClicked = { /* TODO */ },
                    onHistoryClicked = { /* TODO */ },
                    onLeadersClicked = { /* TODO */ },
                    onProfileClicked = { /* TODO */ }
                )
            }
        }
    }
}