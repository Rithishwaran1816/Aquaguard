package com.example.aquaguard.data.repository

import com.example.aquaguard.data.model.WaterReport
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface WaterRepository {
    suspend fun submitWaterReport(report: WaterReport): Result<Unit>
    suspend fun getUserWaterReports(userId: String): Result<List<WaterReport>>
}

class SupabaseWaterRepository : WaterRepository {
    override suspend fun submitWaterReport(report: WaterReport): Result<Unit> {
        return try {
            SupabaseClient.client.postgrest.from("water_reports").insert(report)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getUserWaterReports(userId: String): Result<List<WaterReport>> {
        return try {
            val reports = SupabaseClient.client.postgrest.from("water_reports")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }.decodeList<WaterReport>()
            Result.success(reports)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
