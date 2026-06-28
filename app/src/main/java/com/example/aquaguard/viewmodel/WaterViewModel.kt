package com.example.aquaguard.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaguard.data.model.WaterReport
import com.example.aquaguard.data.repository.WaterRepository
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class WaterQualityState {
    object Idle : WaterQualityState()
    object Loading : WaterQualityState()
    object Success : WaterQualityState()
    data class Error(val message: String) : WaterQualityState()
}

class WaterViewModel(
    private val waterRepository: WaterRepository
) : ViewModel() {
    private val _state = MutableStateFlow<WaterQualityState>(WaterQualityState.Idle)
    val state: StateFlow<WaterQualityState> = _state

    fun submitReport(
        issueType: String,
        description: String,
        severity: Int,
        latitude: Double?,
        longitude: Double?
    ) {
        viewModelScope.launch {
            val userId = SupabaseClient.client.auth.currentUserOrNull()?.id
            if (userId == null) {
                _state.value = WaterQualityState.Error("User not logged in")
                return@launch
            }

            _state.value = WaterQualityState.Loading

            val report = WaterReport(
                userId = userId.toString(),
                issueType = issueType,
                description = description,
                severity = severity,
                latitude = latitude,
                longitude = longitude
            )

            val result = waterRepository.submitWaterReport(report)
            result.onSuccess {
                _state.value = WaterQualityState.Success
            }.onFailure {
                _state.value = WaterQualityState.Error(it.message ?: "Failed to submit report")
            }
        }
    }

    fun resetState() {
        _state.value = WaterQualityState.Idle
    }
}
