package com.example.aquaguard.data.repository

import com.example.aquaguard.data.model.WaterIntake
import java.util.UUID

interface WaterIntakeRepository {
    suspend fun getIntakeLogs(): List<WaterIntake>
    suspend fun logIntake(amountMl: Int): WaterIntake
    suspend fun clearIntakes()
}

class LocalWaterIntakeRepository : WaterIntakeRepository {
    private val intakes = mutableListOf<WaterIntake>()

    override suspend fun getIntakeLogs(): List<WaterIntake> = intakes

    override suspend fun logIntake(amountMl: Int): WaterIntake {
        val intake = WaterIntake(
            id = UUID.randomUUID().toString(),
            amountMl = amountMl,
            timestamp = System.currentTimeMillis()
        )
        intakes.add(intake)
        return intake
    }

    override suspend fun clearIntakes() {
        intakes.clear()
    }
}
