package com.example.arogyanidhi2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.arogyanidhi2.data.model.Hospital
import com.example.arogyanidhi2.data.model.Scheme
import com.example.arogyanidhi2.data.repository.HealthRepository
import com.example.arogyanidhi2.utils.EligibilityEngine
import com.example.arogyanidhi2.utils.SampleData
import com.example.arogyanidhi2.utils.UserQuizData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class HealthViewModel(private val repository: HealthRepository) : ViewModel() {

    private val _schemes = MutableStateFlow<List<Scheme>>(emptyList())
    val schemes: StateFlow<List<Scheme>> = _schemes.asStateFlow()

    private val _hospitals = MutableStateFlow<List<Hospital>>(emptyList())
    val hospitals: StateFlow<List<Hospital>> = _hospitals.asStateFlow()

    private val _eligibleSchemes = MutableStateFlow<List<Scheme>>(emptyList())
    val eligibleSchemes: StateFlow<List<Scheme>> = _eligibleSchemes.asStateFlow()

    private val _quizData = MutableStateFlow(UserQuizData("", "", false, "", ""))
    val quizData: StateFlow<UserQuizData> = _quizData.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        viewModelScope.launch {
            repository.allSchemes.collectLatest {
                if (it.isEmpty()) {
                    repository.initializeData(SampleData.schemes, SampleData.hospitals)
                }
                _schemes.value = it
            }
        }
        viewModelScope.launch {
            repository.allHospitals.collectLatest {
                _hospitals.value = it
            }
        }
    }

    fun updateQuizData(newData: UserQuizData) {
        _quizData.value = newData
    }

    fun calculateEligibility() {
        viewModelScope.launch {
            _isLoading.value = true
            // Simulate processing
            kotlinx.coroutines.delay(1500)
            _eligibleSchemes.value = EligibilityEngine.getEligibleSchemes(_quizData.value, _schemes.value)
            _isLoading.value = false
        }
    }

    fun searchHospitals(district: String) {
        viewModelScope.launch {
            repository.getHospitalsByDistrict(district).collectLatest {
                _hospitals.value = it
            }
        }
    }
}

class HealthViewModelFactory(private val repository: HealthRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(HealthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return HealthViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
