package com.ableready.app

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityDisabilitySafetyBinding
import com.google.android.material.card.MaterialCardView

class DisabilitySafetyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDisabilitySafetyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDisabilitySafetyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (14 * density).toInt()

        DisabilitySafetyProvider.getGuidance().forEach { item ->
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

            val tvGroup = TextView(this).apply {
                text = item.group
                textSize = 18f
                setTextColor(ContextCompat.getColor(this@DisabilitySafetyActivity, R.color.primary_blue))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvTips = TextView(this).apply {
                text = item.tips
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@DisabilitySafetyActivity, R.color.primary_text))
                setPadding(0, (8 * density).toInt(), 0, 0)
                setLineSpacing(0f, 1.25f)
            }

            content.addView(tvGroup)
            content.addView(tvTips)
            card.addView(content)
            binding.containerDisabilitySafety.addView(card)
        }
    }
}
