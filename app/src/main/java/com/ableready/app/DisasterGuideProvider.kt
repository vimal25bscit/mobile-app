package com.ableready.app

data class DisasterGuide(
    val title: String,
    val summary: String,
    val actionTips: String
)

object DisasterGuideProvider {

    fun getGuides(): List<DisasterGuide> = listOf(
        DisasterGuide(
            title = "Floods",
            summary = "Rapidly rising water can block accessible routes and cut power.",
            actionTips = "• Move to higher ground or upper floors early.\n• Avoid walking or driving through floodwater.\n• Keep mobility aids and backup batteries in waterproof bags."
        ),
        DisasterGuide(
            title = "Earthquakes",
            summary = "Sudden ground shaking can cause falling hazards and debris.",
            actionTips = "• Drop, Cover, and Hold On (or lock wheelchair brakes and cover your head).\n• Stay away from windows and heavy furniture.\n• Expect aftershocks and check evacuation paths."
        ),
        DisasterGuide(
            title = "Cyclones",
            summary = "High winds, heavy rain, and storm surges require early sheltering.",
            actionTips = "• Secure loose outdoor items and stay indoors away from glass.\n• Charge medical devices and power banks before landfall.\n• Monitor visual and audio weather alerts."
        ),
        DisasterGuide(
            title = "Fires",
            summary = "Smoke and heat spread quickly; every second counts for evacuation.",
            actionTips = "• Stay low under smoke and use accessible exits—never use elevators.\n• Feel doors for heat before opening.\n• Keep a whistle or flashlight to signal responders."
        )
    )
}
