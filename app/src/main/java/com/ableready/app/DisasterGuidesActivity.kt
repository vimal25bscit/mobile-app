package com.ableready.app

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityDisasterGuidesBinding
import com.google.android.material.card.MaterialCardView

class DisasterGuidesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDisasterGuidesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDisasterGuidesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (14 * density).toInt()

        DisasterGuideProvider.getGuides().forEach { guide ->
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

            val tvTitle = TextView(this).apply {
                text = guide.title
                textSize = 18f
                setTextColor(ContextCompat.getColor(this@DisasterGuidesActivity, R.color.primary_blue))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvSummary = TextView(this).apply {
                text = guide.summary
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@DisasterGuidesActivity, R.color.secondary_text))
                setPadding(0, (6 * density).toInt(), 0, (8 * density).toInt())
            }

            val tvTips = TextView(this).apply {
                text = guide.actionTips
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@DisasterGuidesActivity, R.color.primary_text))
                setLineSpacing(0f, 1.25f)
            }

            content.addView(tvTitle)
            content.addView(tvSummary)
            content.addView(tvTips)
            card.addView(content)
            binding.containerGuides.addView(card)
        }
    }
}
