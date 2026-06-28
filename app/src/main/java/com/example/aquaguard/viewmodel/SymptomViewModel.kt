package com.example.aquaguard.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.aquaguard.data.model.SymptomReport
import com.example.aquaguard.data.repository.SymptomRepository
import com.example.aquaguard.data.remote.SupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.gotrue.auth
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed class SymptomState {
    object Idle : SymptomState()
    object Loading : SymptomState()
    object Success : SymptomState()
    data class Error(val message: String) : SymptomState()
}

class SymptomViewModel(
    private val symptomRepository: SymptomRepository
) : ViewModel() {
    private val _symptomState = MutableStateFlow<SymptomState>(SymptomState.Idle)
    val symptomState: StateFlow<SymptomState> = _symptomState

    fun reportSymptom(symptoms: String, severity: Int, duration: String, notes: String) {
        viewModelScope.launch {
            Log.d("SYMPTOM", "Submit button pressed")
            val user = SupabaseClient.client.auth.currentUserOrNull()
            Log.d("SYMPTOM", "User ID = ${user?.id}")
            Log.d("SYMPTOM", "Symptoms = $symptoms")
            Log.d("SYMPTOM", "Severity = $severity")
            Log.d("SYMPTOM", "Duration = $duration")
            Log.d("SYMPTOM", "Notes = $notes")

            val userId = user?.id
            if (userId == null) {
                _symptomState.value = SymptomState.Error("User not logged in")
                Log.e("SYMPTOM", "User not logged in")
                return@launch
            }

            _symptomState.value = SymptomState.Loading
            
            val report = SymptomReport(
                userId = userId.toString(),
                symptoms = symptoms,
                severity = severity,
                duration = duration,
                notes = notes
            )
            
            val result = symptomRepository.logSymptom(report)
            result.onSuccess {
                Log.d("SYMPTOM", "Insert successful")
                _symptomState.value = SymptomState.Success
            }.onFailure { e ->
                Log.e("SYMPTOM", e.message ?: "Unknown error", e)
                _symptomState.value = SymptomState.Error(e.message ?: "Failed to log symptom")
            }
        }
    }

    fun resetState() {
        _symptomState.value = SymptomState.Idle
    }
}
