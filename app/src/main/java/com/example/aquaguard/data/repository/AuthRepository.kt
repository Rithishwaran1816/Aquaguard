package com.example.aquaguard.data.repository

import android.util.Log
import com.example.aquaguard.data.model.UserProfile
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import io.github.jan.supabase.gotrue.providers.builtin.Email
import io.github.jan.supabase.postgrest.postgrest

interface AuthRepository {
    suspend fun login(email: String, password: String): Result<Unit>
    suspend fun signup(name: String, email: String, password: String): Result<Unit>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUserId(): String?
}

class SupabaseAuthRepository : AuthRepository {
    
    override suspend fun login(email: String, password: String): Result<Unit> {
        return try {
            SupabaseClient.client.auth.signInWith(Email) {
                this.email = email
                this.password = password
            }
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Login failed: ${e.message}", e)
            Result.failure(Exception(mapErrorToMessage(e)))
        }
    }

    override suspend fun signup(name: String, email: String, password: String): Result<Unit> {
        return try {
            // signUpWith returns the User object if successful
            val user = SupabaseClient.client.auth.signUpWith(Email) {
                this.email = email
                this.password = password
            }
            
            val userId = user?.id ?: throw Exception("Signup succeeded but user ID is unavailable.")
            
            // Insert profile data into the profiles table
            val profile = UserProfile(
                id = userId,
                name = name,
                email = email
            )
            
            // Postgrest insert for the new user profile
            SupabaseClient.client.postgrest.from("users").insert(profile)
            
            Result.success(Unit)
        } catch (e: Exception) {
            Log.e("SupabaseAuth", "Signup failed: ${e.message}", e)
            Result.failure(Exception(mapErrorToMessage(e)))
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            SupabaseClient.client.auth.signOut()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun getCurrentUserId(): String? {
        return SupabaseClient.client.auth.currentUserOrNull()?.id
    }

    private fun mapErrorToMessage(e: Exception): String {
        val msg = e.message ?: ""
        return when {
            msg.contains("Invalid login credentials", ignoreCase = true) -> 
                "Invalid email or password. Please try again."
            msg.contains("User already registered", ignoreCase = true) -> 
                "An account with this email already exists."
            msg.contains("Email not confirmed", ignoreCase = true) -> 
                "Please verify your email address before signing in."
            msg.contains("network", ignoreCase = true) -> 
                "Network error. Check your internet connection."
            msg.contains("PGRST204", ignoreCase = true) || msg.contains("column", ignoreCase = true) ->
                "Database configuration error. Please contact support."
            else -> "An unexpected error occurred. Please try again later."
        }
    }
}
