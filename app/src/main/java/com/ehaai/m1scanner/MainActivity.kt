
package com.ehaai.m1scanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "EHA AI M1 SCANNER",
                color = Navy,
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                "LIVE MARKET SIGNAL SCANNER",
                color = Muted,
                fontSize = 14.sp
            )

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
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

                    Text("SCAN INTERVAL", color = Muted)

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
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
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        "MARKET SIGNAL",
                        color = Muted,
                        fontSize = 14.sp
                    )

                    Text(
                        "WAIT",
                        color = Blue,
                        fontSize = 38.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "No live signal available yet",
                        color = Muted
                    )

                    HorizontalDivider()

                    Text("Market: $market", color = Navy)
                    Text("Scan interval: $interval", color = Navy)
                    Text("Chart timeframe: M1", color = Navy)
                }
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Color.White
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        "DATA CONNECTION",
                        color = Navy,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "API NOT CONNECTED",
                        color = Color(0xFFD97706),
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        "Live market data will appear after API integration."
                    )
                }
            }

            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Blue
                )
            ) {
                Text("START SCANNER")
            }

            Text(
                "Manual trade approval only. No automatic trading.",
                color = Muted,
                fontSize = 12.sp
            )
        }
    }
}
