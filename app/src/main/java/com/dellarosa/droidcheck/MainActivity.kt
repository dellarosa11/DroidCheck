package com.dellarosa.droidcheck

import android.os.Bundle
import BatteryRepositoryImpl
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val batteryRepository = BatteryRepositoryImpl(applicationContext)

        val percentage = batteryRepository.getBatteryPercentage()

        Log.d("BATTERY", "Battery percentage: $percentage%")


    }
}

