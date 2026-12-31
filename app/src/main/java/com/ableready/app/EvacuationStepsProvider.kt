package com.ableready.app

data class EvacuationStep(
    val stepNumber: Int,
    val title: String,
    val instruction: String
)

object EvacuationStepsProvider {

    fun getSteps(): List<EvacuationStep> = listOf(
        EvacuationStep(
            stepNumber = 1,
            title = "Stay Calm & Verify Alert",
            instruction = "Check official emergency alerts and listen for evacuation orders from local authorities."
        ),
        EvacuationStep(
            stepNumber = 2,
            title = "Grab Your Go-Bag & Aids",
            instruction = "Take your 72-hour go-bag, medications, backup batteries, and essential mobility, hearing, or vision aids."
        ),
        EvacuationStep(
            stepNumber = 3,
            title = "Secure Your Home",
            instruction = "If time permits, turn off gas/water valves, unplug non-essential appliances, and lock doors."
        ),
        EvacuationStep(
            stepNumber = 4,
            title = "Use Accessible Exit Routes",
            instruction = "Follow your pre-planned accessible exit route. Never use elevators during fires or earthquakes."
        ),
        EvacuationStep(
            stepNumber = 5,
            title = "Notify Your Support Network",
            instruction = "Send a quick message to your emergency contact or caregiver with your destination and status."
        ),
        EvacuationStep(
            stepNumber = 6,
            title = "Check In at Safe Shelter",
            instruction = "Proceed to the nearest accessible emergency shelter and inform staff of any medical or accessibility needs."
        )
    )
}
