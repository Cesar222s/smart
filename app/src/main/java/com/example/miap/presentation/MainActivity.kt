package com.example.miap.presentation

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            SmartWatchApp()
        }
    }
}

@Composable
fun SmartWatchApp() {
    MaterialTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            SensorScreen()
        }
    }
}

@Composable
fun SensorScreen() {
    var heartRate by remember { mutableStateOf(72) }
    var accelX by remember { mutableStateOf(0f) }
    var accelY by remember { mutableStateOf(0f) }
    var accelZ by remember { mutableStateOf(0f) }

    val context = androidx.compose.ui.platform.LocalContext.current

    // Simulación de sensores + envío al celular
    LaunchedEffect(Unit) {
        while (true) {
            heartRate = Random.nextInt(60, 120)
            accelX = Random.nextDouble(-3.0, 3.0).toFloat()
            accelY = Random.nextDouble(-3.0, 3.0).toFloat()
            accelZ = Random.nextDouble(-3.0, 3.0).toFloat()

            // 🔥 ENVÍO AL CELULAR
            val intent = Intent("SMARTWATCH_DATA")
            intent.putExtra("bpm", heartRate)
            intent.putExtra("accelX", accelX)
            intent.putExtra("accelY", accelY)
            intent.putExtra("accelZ", accelZ)
            context.sendBroadcast(intent)

            delay(1000)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(6.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(text = "SmartWatch", fontSize = 14.sp)
        Spacer(modifier = Modifier.height(6.dp))

        Text(text = "❤️ FC: $heartRate BPM", fontSize = 16.sp)

        Spacer(modifier = Modifier.height(10.dp))

        Text(text = "📡 Acelerómetro", fontSize = 14.sp)
        Spacer(modifier = Modifier.height(4.dp))

        Text(text = "X = %.2f".format(accelX), fontSize = 12.sp)
        Text(text = "Y = %.2f".format(accelY), fontSize = 12.sp)
        Text(text = "Z = %.2f".format(accelZ), fontSize = 12.sp)
    }
}
