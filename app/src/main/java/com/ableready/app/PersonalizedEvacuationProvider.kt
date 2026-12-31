package com.ableready.app

import android.content.Context

object PersonalizedEvacuationProvider {

    fun getChecklistItems(context: Context): List<Pair<String, String>> {
        val assessPrefs = context.getSharedPreferences("ableready_accessibility_assessment", Context.MODE_PRIVATE)
        val medicalPrefs = context.getSharedPreferences("ableready_medical", Context.MODE_PRIVATE)
        val caregiverPrefs = context.getSharedPreferences("ableready_caregiver", Context.MODE_PRIVATE)

        val items = mutableListOf(
            "pe_gobag" to "Grab your 72-hour emergency go-bag and IDs",
            "pe_alerts" to "Check official evacuation route and shelter status"
        )

        if (assessPrefs.getBoolean("mobility", false)) {
            items.add("pe_mobility" to "Prepare wheelchair/walker and confirm accessible exit")
        }
        if (assessPrefs.getBoolean("hearing", false)) {
            items.add("pe_hearing" to "Pack spare hearing-aid batteries, whistle, and alert cards")
        }
        if (assessPrefs.getBoolean("vision", false)) {
            items.add("pe_vision" to "Pack spare white cane and tactile-labeled essentials")
        }
        if (assessPrefs.getBoolean("medical_device", false)) {
            items.add("pe_power" to "Pack backup batteries and power cables for medical devices")
        }
        if (assessPrefs.getBoolean("medication", false) || !medicalPrefs.getString("medications", "").isNullOrBlank()) {
            items.add("pe_meds" to "Pack 7-day supply of medications and allergy/medical card")
        }
        if (!caregiverPrefs.getString("name", "").isNullOrBlank()) {
            val caregiverName = caregiverPrefs.getString("name", "caregiver")
            items.add("pe_caregiver" to "Notify $caregiverName of your evacuation status")
        }
        return items
    }
}
