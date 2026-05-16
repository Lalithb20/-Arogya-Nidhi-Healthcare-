package com.example.arogyanidhi2.utils

import com.example.arogyanidhi2.data.model.Scheme

data class UserQuizData(
    val income: String,
    val occupation: String,
    val hasBPLCard: Boolean,
    val district: String,
    val familyCategory: String
)

object EligibilityEngine {
    fun getEligibleSchemes(userData: UserQuizData, allSchemes: List<Scheme>): List<Scheme> {
        val eligibleSchemes = mutableListOf<Scheme>()

        for (scheme in allSchemes) {
            var isEligible = false

            when (scheme.name) {
                "Ayushman Bharat" -> {
                    if (userData.income == "Under 1 Lakh" && userData.hasBPLCard) {
                        isEligible = true
                    }
                }
                "Farmer Health Scheme" -> {
                    if (userData.occupation == "Farmer") {
                        isEligible = true
                    }
                }
                "Senior Citizen Medical Aid" -> {
                    if (userData.occupation == "Senior Citizen" || userData.familyCategory == "Senior Citizen") {
                        isEligible = true
                    }
                }
                "Maternal Health Support" -> {
                    if (userData.familyCategory == "Women") {
                        isEligible = true
                    }
                }
                "Disability Assistance" -> {
                    if (userData.familyCategory == "Disabled Member") {
                        isEligible = true
                    }
                }
                "State Rural Health Assistance" -> {
                    if (userData.income != "Above 5 Lakhs" && !userData.hasBPLCard) {
                        isEligible = true
                    }
                }
                else -> {
                    // Default logic for other schemes if any
                    if (userData.income == "Under 1 Lakh") {
                        isEligible = true
                    }
                }
            }

            if (isEligible) {
                eligibleSchemes.add(scheme)
            }
        }

        return eligibleSchemes
    }
}
