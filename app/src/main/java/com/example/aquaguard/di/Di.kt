package com.example.aquaguard.di

import com.example.aquaguard.data.repository.AuthRepository
import com.example.aquaguard.data.repository.SupabaseAuthRepository
import com.example.aquaguard.data.repository.UserRepository
import com.example.aquaguard.data.repository.SupabaseUserRepository
import com.example.aquaguard.data.repository.WaterIntakeRepository
import com.example.aquaguard.data.repository.LocalWaterIntakeRepository
import com.example.aquaguard.data.repository.WaterRepository
import com.example.aquaguard.data.repository.SupabaseWaterRepository
import com.example.aquaguard.data.repository.SymptomRepository
import com.example.aquaguard.data.repository.SupabaseSymptomRepository
import com.example.aquaguard.data.repository.ChatRepository
import com.example.aquaguard.data.repository.GeminiChatRepository

// Dependency Injection Service Locator Container for AquaGuard
interface AppContainer {
    val userRepository: UserRepository
    val waterIntakeRepository: WaterIntakeRepository
    val waterRepository: WaterRepository
    val symptomRepository: SymptomRepository
    val authRepository: AuthRepository
    val chatRepository: ChatRepository
}

class AppContainerImpl : AppContainer {
    
    // ... same overrides ...
    override val userRepository: UserRepository by lazy {
        SupabaseUserRepository()
    }
    
    override val waterIntakeRepository: WaterIntakeRepository by lazy {
        LocalWaterIntakeRepository()
    }

    override val waterRepository: WaterRepository by lazy {
        SupabaseWaterRepository()
    }
    
    override val symptomRepository: SymptomRepository by lazy {
        SupabaseSymptomRepository()
    }

    override val authRepository: AuthRepository by lazy {
        SupabaseAuthRepository()
    }

    override val chatRepository: ChatRepository by lazy {
        GeminiChatRepository()
    }
}
