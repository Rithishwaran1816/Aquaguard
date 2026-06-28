package com.example.aquaguard.data.remote

import com.example.aquaguard.data.model.HealthMetrics
import com.example.aquaguard.data.model.SymptomReport
import com.example.aquaguard.data.model.User
import com.example.aquaguard.data.model.WaterIntake

// Interface stub representing remote server API endpoints
interface AquaGuardApi {
    suspend fun getUserProfile(userId: String): User
    suspend fun syncWaterIntake(intakes: List<WaterIntake>): Boolean
    suspend fun uploadSymptomReport(report: SymptomReport): Boolean
    suspend fun getAdvisoryMetrics(userId: String): HealthMetrics
}
