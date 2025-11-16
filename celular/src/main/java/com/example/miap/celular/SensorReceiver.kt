package com.example.miap.celular

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class SensorReceiver : BroadcastReceiver() {

    companion object {
        var onDataReceived: ((Int, Float, Float, Float) -> Unit)? = null
    }

    override fun onReceive(context: Context, intent: Intent) {

        if (intent.action == Constants.ACTION_SMARTWATCH) {

            val bpm = intent.getIntExtra(Constants.EXTRA_BPM, -1)
            val x = intent.getFloatExtra(Constants.EXTRA_ACCEL_X, 0f)
            val y = intent.getFloatExtra(Constants.EXTRA_ACCEL_Y, 0f)
            val z = intent.getFloatExtra(Constants.EXTRA_ACCEL_Z, 0f)

            onDataReceived?.invoke(bpm, x, y, z)
        }
    }
}