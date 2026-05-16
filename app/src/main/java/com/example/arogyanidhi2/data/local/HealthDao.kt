package com.example.arogyanidhi2.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.arogyanidhi2.data.model.Hospital
import com.example.arogyanidhi2.data.model.Scheme
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {
    @Query("SELECT * FROM schemes")
    fun getAllSchemes(): Flow<List<Scheme>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSchemes(schemes: List<Scheme>)

    @Query("SELECT * FROM hospitals")
    fun getAllHospitals(): Flow<List<Hospital>>

    @Query("SELECT * FROM hospitals WHERE district = :district")
    fun getHospitalsByDistrict(district: String): Flow<List<Hospital>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHospitals(hospitals: List<Hospital>)
}
