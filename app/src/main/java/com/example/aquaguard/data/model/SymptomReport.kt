package com.example.aquaguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SymptomReport(
    val id: String? = null,
    @SerialName("user_id")
    val userId: String,
    val symptoms: String,
    val severity: Int,
    val duration: String,
    val notes: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    @SerialName("created_at")
    val createdAt: String? = null
)
