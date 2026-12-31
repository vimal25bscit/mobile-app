package com.ableready.app

import android.content.Context

object EmergencyPlanGenerator {

    fun generateFromPreferences(context: Context): String {
        val profilePrefs = context.getSharedPreferences("ableready_profile", Context.MODE_PRIVATE)
        val assessPrefs = context.getSharedPreferences("ableready_accessibility_assessment", Context.MODE_PRIVATE)

        val name = profilePrefs.getString("name", "")?.ifBlank { "User" } ?: "User"
        val bloodGroup = profilePrefs.getString("blood_group", "")?.ifBlank { "Not specified" } ?: "Not specified"
        val address = profilePrefs.getString("address", "")?.ifBlank { "Not specified" } ?: "Not specified"

        val mobility = assessPrefs.getBoolean("mobility", false)
        val hearing = assessPrefs.getBoolean("hearing", false)
        val vision = assessPrefs.getBoolean("vision", false)
        val medicalDevice = assessPrefs.getBoolean("medical_device", false)
        val medication = assessPrefs.getBoolean("medication", false)
        val communication = assessPrefs.getString("communication", "")?.ifBlank { "Standard phone/SMS" } ?: "Standard phone/SMS"
        val notes = assessPrefs.getString("notes", "").orEmpty()

        val sb = StringBuilder()
        sb.appendLine("PERSONAL EMERGENCY PLAN — $name")
        sb.appendLine("Blood Group: $bloodGroup")
        sb.appendLine("Home Address: $address")
        sb.appendLine("Preferred Communication: $communication")
        sb.appendLine()
        sb.appendLine("ACTION CHECKLIST:")

        if (mobility) {
            sb.appendLine("• Mobility: Identify ground-floor/accessible exits and pre-arrange lift/evacuation assistance.")
        }
        if (hearing) {
            sb.appendLine("• Hearing: Enable visual & vibration emergency alerts; keep a whistle and flashlight in your go-bag.")
        }
        if (vision) {
            sb.appendLine("• Vision: Label emergency supplies with tactile markers/large print and map tactile evacuation routes.")
        }
        if (medicalDevice) {
            sb.appendLine("• Power-Dependent Devices: Keep backup batteries/power bank charged and register with local utility priority restore.")
        }
        if (medication) {
            sb.appendLine("• Medication: Pack a 7-day supply of critical medications and a copy of prescriptions in your go-bag.")
        }
        if (!mobility && !hearing && !vision && !medicalDevice && !medication) {
            sb.appendLine("• General Preparedness: Keep a 72-hour go-bag with water, flashlight, first-aid kit, and ID copies.")
        }
        if (notes.isNotBlank()) {
            sb.appendLine()
            sb.appendLine("ADDITIONAL SUPPORT NOTES:")
            sb.appendLine(notes)
        }
        return sb.toString().trim()
    }
}
