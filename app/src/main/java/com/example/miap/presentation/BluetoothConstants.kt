package com.example.miap

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import kotlin.random.Random
import java.util.Timer
import java.util.TimerTask

class BluetoothConstants : Service() {

    companion object {
        // Callback para notificar BPM a la Activity
        var onBpmChanged: ((Int) -> Unit)? = null
    }

    private var timer: Timer? = null
    private val handler = Handler(Looper.getMainLooper())

    // Estado interno: bpm actual
    private var currentBpm = 72

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startSimulation()
    }

    override fun onDestroy() {
        stopSimulation()
        super.onDestroy()
    }

    private fun startSimulation() {
        // Cambios suaves en bpm cada 1s
        timer = Timer()
        val task = object : TimerTask() {
            override fun run() {
                // Genera variación pequeña para que se vea realista
                val cambio = Random.nextInt(-2, 3) // -2 .. +2
                currentBpm = (currentBpm + cambio).coerceIn(50, 120)
                // A veces simula un pico (ejercicio corto)
                if (Random.nextDouble() < 0.03) {
                    currentBpm = (currentBpm + Random.nextInt(10, 30)).coerceAtMost(160)
                }
                handler.post {
                    onBpmChanged?.invoke(currentBpm)
                }
            }
        }
        timer?.scheduleAtFixedRate(task, 0, 1000)
    }

    private fun stopSimulation() {
        timer?.cancel()
        timer = null
    }
}
