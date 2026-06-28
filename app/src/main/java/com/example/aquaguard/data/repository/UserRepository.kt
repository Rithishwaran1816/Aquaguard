package com.example.aquaguard.data.repository

import com.example.aquaguard.data.model.User
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.storage.storage
import io.github.jan.supabase.storage.UploadData
import io.ktor.utils.io.ByteReadChannel

interface UserRepository {
    suspend fun getCurrentUser(): User
    suspend fun updateWaterTarget(targetMl: Int)
    suspend fun uploadAvatar(userId: String, bytes: ByteArray): Result<String>
}

// Memory local fallback mock implementation
class LocalUserRepository : UserRepository {
    private var currentUser = User(
        id = "user_123",
        name = "Alex Mercer",
        email = "alex.mercer@aquaguard.io",
        weightKg = 78.0f,
        dailyWaterTargetMl = 3000
    )

    override suspend fun getCurrentUser(): User = currentUser

    override suspend fun updateWaterTarget(targetMl: Int) {
        currentUser = currentUser.copy(dailyWaterTargetMl = targetMl)
    }

    override suspend fun uploadAvatar(userId: String, bytes: ByteArray): Result<String> {
        return Result.success("https://mock-storage.co/avatars/user_avatar_$userId.png")
    }
}

// Supabase-powered implementation
class SupabaseUserRepository : UserRepository {
    
    override suspend fun getCurrentUser(): User {
        val userId = SupabaseClient.client.auth.currentUserOrNull()?.id ?: "unknown"
        // val table = SupabaseClient.client.postgrest.from("profiles")
        // val profileData = table.select()
        
        return User(
            id = userId,
            name = "Supabase User",
            email = "supabase@aquaguard.io",
            weightKg = 80.0f,
            dailyWaterTargetMl = 3000
        )
    }

    override suspend fun updateWaterTarget(targetMl: Int) {
        val userId = SupabaseClient.client.auth.currentUserOrNull()?.id ?: return
        val table = SupabaseClient.client.postgrest.from("profiles")
        
        table.update(
            mapOf(
                "id" to userId,
                "daily_water_target" to targetMl
            )
        )
    }

    override suspend fun uploadAvatar(userId: String, bytes: ByteArray): Result<String> {
        return try {
            val bucket = SupabaseClient.client.storage.from("avatars")
            bucket.upload("avatar_$userId.png", bytes, upsert = true)
            val publicUrl = bucket.publicUrl("avatar_$userId.png")
            Result.success(publicUrl)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
