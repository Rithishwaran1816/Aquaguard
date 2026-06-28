package com.example.aquaguard.data.repository

import android.util.Log
import com.example.aquaguard.data.model.SymptomReport
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest

interface SymptomRepository {
    suspend fun logSymptom(report: SymptomReport): Result<Unit>
    suspend fun getSymptomReports(userId: String): Result<List<SymptomReport>>
}

class SupabaseSymptomRepository : SymptomRepository {
    override suspend fun logSymptom(report: SymptomReport): Result<Unit> {
        return try {
            Log.d("SYMPTOM", "Sending report to Supabase...")
            Log.d("SYMPTOM", report.toString())
            SupabaseClient.client.postgrest.from("symptom_reports").insert(report)
            Log.d("SYMPTOM", "Supabase insert completed")
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("SYMPTOM", "Supabase insert failed", e)
            Result.failure(e)
        }
    }

    override suspend fun getSymptomReports(userId: String): Result<List<SymptomReport>> {
        return try {
            val reports = SupabaseClient.client.postgrest.from("symptom_reports")
                .select {
                    filter {
                        eq("user_id", userId)
                    }
                }.decodeList<SymptomReport>()
            Result.success(reports)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
