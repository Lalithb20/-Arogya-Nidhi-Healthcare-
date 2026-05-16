package com.example.arogyanidhi2.data.repository

import com.example.arogyanidhi2.data.local.HealthDao
import com.example.arogyanidhi2.data.model.Hospital
import com.example.arogyanidhi2.data.model.Scheme
import kotlinx.coroutines.flow.Flow

class HealthRepository(private val healthDao: HealthDao) {
    val allSchemes: Flow<List<Scheme>> = healthDao.getAllSchemes()
    val allHospitals: Flow<List<Hospital>> = healthDao.getAllHospitals()

    fun getHospitalsByDistrict(district: String): Flow<List<Hospital>> {
        return healthDao.getHospitalsByDistrict(district)
    }

    suspend fun initializeData(schemes: List<Scheme>, hospitals: List<Hospital>) {
        healthDao.insertSchemes(schemes)
        healthDao.insertHospitals(hospitals)
    }
}
