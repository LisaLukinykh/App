package com.example.ttlotto.ui.features

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.ttlotto.ui.theme.TTLottoTheme

@Composable
fun WalletScreen(
    onBackClicked: () -> Unit,
    onChooseAmountClicked: () -> Unit,
    onWithdrawClicked: () -> Unit
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClicked) {
                    Icon(imageVector = Icons.Default.ArrowBack, contentDescription = "Back")
                }
                Text("Wallet", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.width(48.dp))
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("Total Balance", style = MaterialTheme.typography.bodySmall)
            Text("$1,250.75", style = MaterialTheme.typography.headlineLarge)
            Text("Playable: $1,200.75 | Bonus: $50.00", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(32.dp))
            Text("Deposit Funds", style = MaterialTheme.typography.headlineSmall)
            // TODO: Add deposit options
            Button(onClick = onChooseAmountClicked, modifier = Modifier.fillMaxWidth()) {
                Text("Choose Amount")
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("Withdraw Funds", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = onWithdrawClicked, modifier = Modifier.fillMaxWidth()) {
                Text("Withdraw")
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("Transaction History", style = MaterialTheme.typography.headlineSmall)
            // TODO: Add transaction history list
        }
    }
}

@Preview(showBackground = true)
@Composable
fun WalletScreenPreview() {
    TTLottoTheme {
        WalletScreen({}, {}, {})
    }
}