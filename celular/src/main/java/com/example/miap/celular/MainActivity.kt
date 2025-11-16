package com.example.miap.celular

import android.os.Bundle
import android.content.IntentFilter
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    private val receptor = SensorReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Registrar el receptor
        registerReceiver(
            receptor,
            IntentFilter(Constants.ACTION_SMARTWATCH),
            RECEIVER_EXPORTED
        )

        setContent {
            AppPantalla()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(receptor)
    }
}

@Composable
fun AppPantalla() {

    var bpm by remember { mutableStateOf(0) }
    var ax by remember { mutableStateOf(0f) }
    var ay by remember { mutableStateOf(0f) }
    var az by remember { mutableStateOf(0f) }

    SensorReceiver.onDataReceived = { hb, x, y, z ->
        bpm = hb
        ax = x
        ay = y
        az = z
    }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("📱 Celular recibiendo datos", fontSize = 22.sp)
            Spacer(modifier = Modifier.height(20.dp))

            Text("❤️ Frecuencia cardíaca", fontSize = 18.sp)
            Text("$bpm BPM", fontSize = 28.sp)

            Spacer(modifier = Modifier.height(24.dp))

            Text("📡 Acelerómetro", fontSize = 18.sp)
            Text("X = $ax", fontSize = 20.sp)
            Text("Y = $ay", fontSize = 20.sp)
            Text("Z = $az", fontSize = 20.sp)
        }
    }
}
