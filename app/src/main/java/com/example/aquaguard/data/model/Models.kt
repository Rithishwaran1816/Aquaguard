package com.example.aquaguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.util.Date

// 1. User
@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val weightKg: Float = 0f,
    val dailyWaterTargetMl: Int = 0
)

@Serializable
data class UserProfile(
    val id: String,
    val name: String,
    val email: String,
    @SerialName("created_at")
    val createdAt: String? = null
)

@Serializable
data class WaterIntake(
    val id: String,
    val amountMl: Int,
    val timestamp: Long,
    val weeklySafetyPercentage: Float = 100.0f
)

// 4. RiskAssessment
enum class RiskLevel {
    LOW,
    MEDIUM,
    HIGH
}

data class RiskAssessment(
    val id: String,
    val riskScore: Int,
    val riskLevel: RiskLevel,
    val summary: String,
    val createdTime: Date
)

// 5. Hospital
data class Hospital(
    val id: String,
    val name: String,
    val distanceKm: Float,
    val address: String,
    val phone: String,
    val latitude: Double,
    val longitude: Double,
    val isEmergencyAvailable: Boolean
)

// 6. Alert
enum class AlertSeverity {
    INFO,
    WARNING,
    CRITICAL
}

data class Alert(
    val id: String,
    val title: String,
    val description: String,
    val severity: AlertSeverity,
    val zone: String,
    val timestamp: Date
)

// 7. Notification
data class Notification(
    val id: String,
    val title: String,
    val message: String,
    val isRead: Boolean,
    val timestamp: Date
)

// 8. FamilyMember
data class FamilyMember(
    val id: String,
    val name: String,
    val relationship: String,
    val phone: String,
    val isEmergencyContact: Boolean
)

// Auxiliary HealthMetrics summary
data class HealthMetrics(
    val hydrationPercentage: Int,
    val overallStatus: String,
    val lastUpdated: Date
)
