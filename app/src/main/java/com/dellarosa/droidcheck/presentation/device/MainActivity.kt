package com.dellarosa.droidcheck.presentation.device

import android.os.Bundle
import BatteryRepositoryImpl
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.dellarosa.droidcheck.R

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Display battery percentage
        val batteryRepository = BatteryRepositoryImpl(applicationContext)
        val percentage = batteryRepository.getBatteryPercentage()
        val batteryText = findViewById<TextView>(R.id.tvBatteryPercentage)
        batteryText.text = percentage?.let { "Battery: $it%" } ?: "Battery: N/A"


    }
}

