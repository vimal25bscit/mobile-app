package com.ableready.app

data class SafetyGuideline(
    val category: String,
    val details: String
)

object SafetyGuidelinesProvider {

    fun getGuidelines(): List<SafetyGuideline> = listOf(
        SafetyGuideline(
            category = "Home & Exit Readiness",
            details = "• Keep hallways, ramps, and doorways clear of clutter.\n• Practice two accessible exit routes from every room.\n• Anchor heavy shelves, water heaters, and cabinets to walls."
        ),
        SafetyGuideline(
            category = "72-Hour Emergency Go-Bag",
            details = "• Pack 3 days of water, non-perishable food, and a manual can opener.\n• Include a flashlight, whistle, first-aid kit, and spare batteries.\n• Store waterproof copies of IDs, medical records, and prescriptions."
        ),
        SafetyGuideline(
            category = "Communication & Alerts",
            details = "• Enable government emergency alerts with vibration and flash.\n• Designate an out-of-area emergency contact for family check-ins.\n• Keep a printed list of local emergency and caregiver phone numbers."
        ),
        SafetyGuideline(
            category = "Medical & Power Backup",
            details = "• Maintain at least a 7-day supply of critical medications.\n• Keep portable power banks charged for phones and medical devices.\n• Register power-dependent medical equipment with your utility provider."
        )
    )
}
