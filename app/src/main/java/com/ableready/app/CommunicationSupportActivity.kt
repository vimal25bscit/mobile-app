package com.ableready.app

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityCommunicationSupportBinding
import com.google.android.material.button.MaterialButton
import java.util.Locale

class CommunicationSupportActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var binding: ActivityCommunicationSupportBinding
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    private val quickPhrases = listOf(
        "I need medical assistance.",
        "I use a wheelchair and need accessible evacuation.",
        "I am Deaf / hard of hearing. Please write or use gestures.",
        "I am blind / low vision. Please guide me.",
        "I need power for my medical device.",
        "Please contact my emergency contact."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCommunicationSupportBinding.inflate(layoutInflater)
        setContentView(binding.root)

        tts = TextToSpeech(this, this)

        val marginBottom = (8 * resources.displayMetrics.density).toInt()
        quickPhrases.forEach { phrase ->
            val btn = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = phrase
                isAllCaps = false
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, marginBottom) }
                setOnClickListener {
                    displayAndSpeak(phrase)
                }
            }
            binding.containerQuickPhrases.addView(btn)
        }

        binding.btnSpeakMessage.setOnClickListener {
            val custom = binding.etCustomMessage.text?.toString()?.trim().orEmpty()
            val message = custom.ifBlank { binding.tvLargeDisplay.text.toString() }
            displayAndSpeak(message)
        }
    }

    private fun displayAndSpeak(message: String) {
        binding.tvLargeDisplay.text = message
        if (ttsReady) {
            tts?.speak(message, TextToSpeech.QUEUE_FLUSH, null, "ableready_comm")
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale.US)
            ttsReady = result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}
