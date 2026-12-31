package com.ableready.app

data class EmergencyShelter(
    val name: String,
    val address: String,
    val accessibility: String,
    val facilities: String
)

object ShelterProvider {

    fun getShelters(): List<EmergencyShelter> = listOf(
        EmergencyShelter(
            name = "Central Community Relief Center",
            address = "120 Main St, Downtown",
            accessibility = "Wheelchair ramps, accessible restrooms, tactile signage",
            facilities = "Medical aid station, backup generator, drinking water, charging ports"
        ),
        EmergencyShelter(
            name = "Northside High School Gymnasium",
            address = "450 Oak Ave, North District",
            accessibility = "Ground-floor entry, wide doorways, sign-language volunteer",
            facilities = "Cots, hot meals, family rooms, pet-friendly zone"
        ),
        EmergencyShelter(
            name = "Eastview Civic Auditorium",
            address = "88 Harbor Rd, Eastside",
            accessibility = "Elevator access, hearing loop system, quiet sensory room",
            facilities = "Oxygen/CPAP power outlets, first-aid clinic, Wi-Fi"
        ),
        EmergencyShelter(
            name = "Westpark Senior & Care Hub",
            address = "310 Pine Blvd, Westpark",
            accessibility = "Step-free access, lift-equipped transport pickup",
            facilities = "24/7 nursing support, refrigerated medication storage, meals"
        )
    )
}
