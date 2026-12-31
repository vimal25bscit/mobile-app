package com.ableready.app

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityEvacuationBinding
import com.google.android.material.card.MaterialCardView

class EvacuationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEvacuationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEvacuationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (12 * density).toInt()

        EvacuationStepsProvider.getSteps().forEach { step ->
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

            val tvHeader = TextView(this).apply {
                text = "Step ${step.stepNumber}: ${step.title}"
                textSize = 17f
                setTextColor(ContextCompat.getColor(this@EvacuationActivity, R.color.primary_blue))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvInstruction = TextView(this).apply {
                text = step.instruction
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@EvacuationActivity, R.color.primary_text))
                setPadding(0, (6 * density).toInt(), 0, 0)
                setLineSpacing(0f, 1.25f)
            }

            content.addView(tvHeader)
            content.addView(tvInstruction)
            card.addView(content)
            binding.containerEvacuationSteps.addView(card)
        }
    }
}
