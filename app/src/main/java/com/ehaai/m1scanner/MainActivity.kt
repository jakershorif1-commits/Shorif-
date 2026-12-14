
package com.ehaai.m1scanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF14263D)
private val Blue = Color(0xFF2878D0)
private val PaleBlue = Color(0xFFEAF3FC)
private val Muted = Color(0xFF65758A)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                ScannerHome()
            }
        }
    }
}

@Composable
fun ScannerHome() {
    var market by remember { mutableStateOf("Crypto") }
    var interval by remember { mutableStateOf("6 sec") }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = PaleBlue
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "EHA AI M1 SCANNER",
                color = Navy,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "AI MARKET SIGNAL SCANNER",
                color = Muted
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("SELECT MARKET", color = Muted)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Crypto", "Forex", "Stocks").forEach {
                            FilterChip(
                                selected = market == it,
                                onClick = { market = it },
                                label = { Text(it) }
                            )
                        }
                    }
                }
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(Modifier.padding(16.dp)) {
                    Text("SCAN INTERVAL", color = Muted)
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        listOf("3 sec", "6 sec", "30 sec", "1 min").forEach {
                            FilterChip(
                                selected = interval == it,
                                onClick = { interval = it },
                                label = { Text(it) }
                            )
                        }
                    }
                }
            }

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = Navy
                )
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("CURRENT SIGNAL", color = Color.White)
                    Text(
                        "WAIT",
                        color = Color(0xFFFFD166),
                        fontSize = 42.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        "Live data not connected",
                        color = Color.White
                    )
                }
            }

            Button(
                onClick = {},
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("START SCANNER")
            }

            Text("Market: $market", color = Navy)
            Text("Interval: $interval", color = Navy)

            Text(
                "Manual trade approval required.",
                color = Muted
            )
        }
    }
}
