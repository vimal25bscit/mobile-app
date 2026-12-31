package com.ableready.app

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivitySafetyGuidelinesBinding
import com.google.android.material.card.MaterialCardView

class SafetyGuidelinesActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySafetyGuidelinesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySafetyGuidelinesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (14 * density).toInt()

        SafetyGuidelinesProvider.getGuidelines().forEach { guideline ->
            val card = MaterialCardView(this).apply {
                radius = 12 * density
                cardElevation = 2 * density
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, marginBottom) }
            }

            val content = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(pad, pad, pad, pad)
            }

            val tvCategory = TextView(this).apply {
                text = guideline.category
                textSize = 18f
                setTextColor(ContextCompat.getColor(this@SafetyGuidelinesActivity, R.color.primary_blue))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvDetails = TextView(this).apply {
                text = guideline.details
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@SafetyGuidelinesActivity, R.color.primary_text))
                setPadding(0, (8 * density).toInt(), 0, 0)
                setLineSpacing(0f, 1.25f)
            }

            content.addView(tvCategory)
            content.addView(tvDetails)
            card.addView(content)
            binding.containerGuidelines.addView(card)
        }
    }
}
