package com.ableready.app

data class SafetyTipSection(
    val phase: String,
    val tips: String
)

object SafetyTipsProvider {

    fun getTips(): List<SafetyTipSection> = listOf(
        SafetyTipSection(
            phase = "Before a Disaster",
            tips = "• Know your local evacuation zones and accessible shelter locations.\n• Keep your phone, medical devices, and power banks charged.\n• Store emergency contacts and medical details offline."
        ),
        SafetyTipSection(
            phase = "During a Disaster",
            tips = "• Follow official alerts and evacuate early if advised.\n• Stay away from downed power lines, floodwater, and windows.\n• Use your whistle or flashlight to signal for help if trapped."
        ),
        SafetyTipSection(
            phase = "After a Disaster",
            tips = "• Check yourself and others for injuries before moving.\n• Avoid damaged buildings and contaminated tap water.\n• Let your caregiver or emergency contact know you are safe."
        )
    )
}
