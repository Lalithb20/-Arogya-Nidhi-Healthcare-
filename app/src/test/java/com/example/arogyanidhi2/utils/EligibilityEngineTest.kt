package com.example.arogyanidhi2.utils

import com.example.arogyanidhi2.data.model.Scheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class EligibilityEngineTest {

    private val sampleSchemes = listOf(
        Scheme(name = "Ayushman Bharat", description = "", benefits = "", eligibilityCriteria = "", documentsRequired = emptyList()),
        Scheme(name = "Farmer Health Scheme", description = "", benefits = "", eligibilityCriteria = "", documentsRequired = emptyList()),
        Scheme(name = "Senior Citizen Medical Aid", description = "", benefits = "", eligibilityCriteria = "", documentsRequired = emptyList())
    )

    @Test
    fun testAyushmanBharatEligibility() {
        val userData = UserQuizData(
            income = "Under 1 Lakh",
            occupation = "Laborer",
            hasBPLCard = true,
            district = "North",
            familyCategory = "General"
        )
        val result = EligibilityEngine.getEligibleSchemes(userData, sampleSchemes)
        assertTrue(result.any { it.name == "Ayushman Bharat" })
    }

    @Test
    fun testFarmerSchemeEligibility() {
        val userData = UserQuizData(
            income = "2.5–5 Lakhs",
            occupation = "Farmer",
            hasBPLCard = false,
            district = "South",
            familyCategory = "General"
        )
        val result = EligibilityEngine.getEligibleSchemes(userData, sampleSchemes)
        assertTrue(result.any { it.name == "Farmer Health Scheme" })
    }

    @Test
    fun testIneligibilityForHighIncome() {
        val userData = UserQuizData(
            income = "Above 5 Lakhs",
            occupation = "Private Employee",
            hasBPLCard = false,
            district = "Central",
            familyCategory = "General"
        )
        val result = EligibilityEngine.getEligibleSchemes(userData, sampleSchemes)
        assertEquals(0, result.size)
    }
}
