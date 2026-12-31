package com.ableready.app

import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivitySheltersBinding
import com.google.android.material.card.MaterialCardView

class SheltersActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySheltersBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySheltersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (14 * density).toInt()

        ShelterProvider.getShelters().forEach { shelter ->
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

            val tvName = TextView(this).apply {
                text = shelter.name
                textSize = 18f
                setTextColor(ContextCompat.getColor(this@SheltersActivity, R.color.primary_blue))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvAddress = TextView(this).apply {
                text = shelter.address
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@SheltersActivity, R.color.secondary_text))
                setPadding(0, (4 * density).toInt(), 0, (8 * density).toInt())
            }

            val tvDetails = TextView(this).apply {
                text = "Accessibility: ${shelter.accessibility}\nFacilities: ${shelter.facilities}"
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@SheltersActivity, R.color.primary_text))
                setLineSpacing(0f, 1.25f)
            }

            content.addView(tvName)
            content.addView(tvAddress)
            content.addView(tvDetails)
            card.addView(content)
            binding.containerShelters.addView(card)
        }
    }
}
