package com.example.aquaguard.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WaterReport(
    val id: String? = null,
    @SerialName("user_id")
    val userId: String,
    @SerialName("issue_type")
    val issueType: String,
    val description: String,
    val severity: Int,
    @SerialName("image_url")
    val imageUrl: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null,
    @SerialName("created_at")
    val createdAt: String? = null
)
