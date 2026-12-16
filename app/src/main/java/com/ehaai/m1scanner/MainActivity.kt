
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

private val Navy = Color(0xFF101D32)
private val Blue = Color(0xFF2878D0)
private val Green = Color(0xFF18C784)
private val Red = Color(0xFFFF5364)
private val Muted = Color(0xFF91A2B8)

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
    var running by remember { mutableStateOf(false) }

    val markets = listOf("Crypto", "Forex", "Stocks")
    val intervals = listOf("3 sec", "6 sec", "30 sec", "1 min")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Navy)
            .padding(18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(20.dp))

        Text(
            "EHA AI M1 SCANNER",
            color = Color.White,
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "LIVE MARKET SIGNAL DASHBOARD",
            color = Muted,
            fontSize = 11.sp
        )

        Spacer(Modifier.height(25.dp))

        Text("SELECT MARKET", color = Muted)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            markets.forEach { item ->
                Button(
                    onClick = { market = item },
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (market == item) Blue else Color(0xFF263750)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(item)
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Text("SCAN INTERVAL", color = Muted)

        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
            intervals.forEach { item ->
                Button(
                    onClick = { interval = item },
                    contentPadding = PaddingValues(
                        horizontal = 8.dp,
                        vertical = 10.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor =
                            if (interval == item) Blue
                            else Color(0xFF263750)
                    ),
                    modifier = Modifier.weight(1f)
                ) {
                    Text(item, fontSize = 11.sp)
                }
            }
        }

        Spacer(Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = Color(0xFF1D304A)
            ),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("CHART TIMEFRAME", color = Muted)

                Text(
                    "M1",
                    color = Color.White,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(15.dp))

                Text("CURRENT SIGNAL", color = Muted)

                Text(
                    "WAIT",
                    color = Color.Yellow,
                    fontSize = 42.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    "Live signal not connected",
                    color = Muted,
                    fontSize = 12.sp
                )
            }
        }

        Spacer(Modifier.height(20.dp))

        Text("MARKET: $market", color = Color.White)
        Text("SCAN: $interval", color = Color.White)

        Spacer(Modifier.height(15.dp))

        Button(
            onClick = { running = !running },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (running) Red else Green
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (running) "STOP SCANNER" else "START SCANNER",
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(Modifier.height(18.dp))

        Text(
            "DATA CONNECTION: BACKEND NOT CONNECTED",
            color = Red,
            fontSize = 11.sp
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "MANUAL TRADE APPROVAL ONLY",
            color = Green,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.weight(1f))

        Text(
            "EHA AI SCANNER • SIGNALS ARE NOT GUARANTEED",
            color = Muted,
            fontSize = 9.sp
        )
    }
}
