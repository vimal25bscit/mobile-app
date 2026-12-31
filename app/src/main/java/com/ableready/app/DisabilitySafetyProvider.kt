package com.ableready.app

data class DisabilityGuidance(
    val group: String,
    val tips: String
)

object DisabilitySafetyProvider {

    fun getGuidance(): List<DisabilityGuidance> = listOf(
        DisabilityGuidance(
            group = "Mobility Disabilities",
            tips = "• Keep a manual wheelchair or spare walker near your primary exit.\n• Pre-identify ground-floor exits and accessible evacuation transport.\n• Pack tire patch kits, heavy-duty gloves, and cushion pads in your go-bag."
        ),
        DisabilityGuidance(
            group = "Deaf & Hard of Hearing",
            tips = "• Enable visual flash and vibration alerts on your phone.\n• Carry a whistle, notepad, and pre-printed communication cards.\n• Keep spare hearing-aid batteries or chargers in a waterproof pouch."
        ),
        DisabilityGuidance(
            group = "Blind & Low Vision",
            tips = "• Label emergency supplies with Braille, tactile markers, or large high-contrast print.\n• Keep a spare white cane and portable magnifier in your go-bag.\n• Practice evacuation routes using tactile landmarks."
        ),
        DisabilityGuidance(
            group = "Cognitive & Sensory Needs",
            tips = "• Prepare a calm-down kit with noise-canceling headphones or comfort items.\n• Carry a laminated card with your name, emergency contact, and communication needs.\n• Use simple, step-by-step visual checklists during drills."
        ),
        DisabilityGuidance(
            group = "Power-Dependent Medical Needs",
            tips = "• Register with your local utility company for priority power restoration.\n• Keep backup batteries or a portable power station charged at all times.\n• Know the nearest hospital or shelter with backup generators."
        )
    )
}
