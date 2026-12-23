package com.dellarosa.droidcheck.domain.repository
interface BatteryRepository{
    fun getBatteryPercentage(): Int?
}