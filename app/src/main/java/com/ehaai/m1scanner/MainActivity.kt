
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
    var scanning by remember { mutableStateOf(false) }

    val bg = Color(0xFF101827)
    val panel = Color(0xFF1D293B)
    val green = Color(0xFF16C784)
    val white = Color.White

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bg)
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "EHA AI M1 SCANNER",
            color = green,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "LIVE MARKET SIGNAL SCANNER",
            color = white,
            fontSize = 12.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = panel),
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("SELECT MARKET", color = green)

                Spacer(modifier = Modifier.height(12.dp))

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

        Spacer(modifier = Modifier.height(16.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = panel),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("SCAN INTERVAL", color = green)

                Spacer(modifier = Modifier.height(12.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("3 sec", "6 sec", "30 sec", "1 min").forEach {
                        FilterChip(
                            selected = interval == it,
                            onClick = { interval = it },
                            label = { Text(it) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Text("CHART TIMEFRAME: M1", color = white)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(containerColor = panel),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("AI SIGNAL", color = green)

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    "WAIT",
                    color = Color.Yellow,
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Bold
                )

                Text("Live data not connected", color = white)
                Text("Market: $market", color = white)
                Text("Interval: $interval", color = white)
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { scanning = !scanning },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(if (scanning) "STOP SCANNER" else "START SCANNER")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (scanning) "SCANNER STARTED - DEMO UI"
                   else "SCANNER STOPPED",
            color = green
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text("DATA CONNECTION: BACKEND NOT CONNECTED", color = Color.Yellow)

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            "Manual trade approval only",
            color = white,
            fontSize = 14.sp
        )
    }
}
