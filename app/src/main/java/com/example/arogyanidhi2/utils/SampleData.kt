package com.example.arogyanidhi2.utils

import com.example.arogyanidhi2.data.model.Hospital
import com.example.arogyanidhi2.data.model.Scheme

object SampleData {
    val schemes = listOf(
        Scheme(
            name = "Ayushman Bharat",
            description = "National Health Protection Scheme providing health cover up to Rs. 5 Lakhs per family per year.",
            benefits = "Cashless treatment in empaneled hospitals, coverage for pre and post-hospitalization expenses.",
            eligibilityCriteria = "Income under 1 Lakh and BPL card holders.",
            documentsRequired = listOf("Aadhar Card", "BPL Card", "Income Certificate", "Ration Card")
        ),
        Scheme(
            name = "Farmer Health Scheme",
            description = "Special healthcare benefits for registered farmers and their families.",
            benefits = "Subsidized treatment for chronic illnesses and accidental insurance.",
            eligibilityCriteria = "Must be a registered farmer.",
            documentsRequired = listOf("Aadhar Card", "Farmer ID Card", "Land Records")
        ),
        Scheme(
            name = "Senior Citizen Medical Aid",
            description = "Healthcare assistance for citizens above 60 years.",
            benefits = "Free monthly checkups and discounts on medicines.",
            eligibilityCriteria = "Age 60 or above.",
            documentsRequired = listOf("Aadhar Card", "Age Proof", "Residence Proof")
        ),
        Scheme(
            name = "State Rural Health Assistance",
            description = "Regional scheme for low-income families in rural areas.",
            benefits = "Coverage for primary healthcare and essential surgeries.",
            eligibilityCriteria = "Rural residents with income below 5 Lakhs.",
            documentsRequired = listOf("Aadhar Card", "Residence Proof", "Income Certificate")
        )
    )

    val hospitals = listOf(
        Hospital(
            name = "City General Hospital",
            address = "123 Main St, Central District",
            district = "Central",
            phoneNumber = "9876543210",
            acceptedSchemes = listOf("Ayushman Bharat", "State Rural Health Assistance"),
            isGovernment = true
        ),
        Hospital(
            name = "Green Valley Clinic",
            address = "456 Hill Rd, North District",
            district = "North",
            phoneNumber = "9876543211",
            acceptedSchemes = listOf("Farmer Health Scheme"),
            isGovernment = false
        ),
        Hospital(
            name = "Rural Care Center",
            address = "789 Village Way, South District",
            district = "South",
            phoneNumber = "9876543212",
            acceptedSchemes = listOf("Ayushman Bharat", "Senior Citizen Medical Aid"),
            isGovernment = true
        )
    )

    val districts = listOf("Central", "North", "South", "East", "West")
}
