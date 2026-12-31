package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityMedicineListBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

class MedicineListActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMedicineListBinding
    private val medicines = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMedicineListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadMedicines()
        renderMedicines()

        binding.btnAddMedicine.setOnClickListener {
            val name = binding.etMedicineName.text?.toString()?.trim().orEmpty()
            val dosage = binding.etMedicineDosage.text?.toString()?.trim().orEmpty()
            val expiry = binding.etMedicineExpiry.text?.toString()?.trim().orEmpty()
            if (name.isEmpty() || expiry.isEmpty()) {
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val entry = "$name|${dosage.ifBlank { "As prescribed" }}|$expiry"
            medicines.add(entry)
            saveMedicines()
            renderMedicines()

            binding.etMedicineName.text?.clear()
            binding.etMedicineDosage.text?.clear()
            binding.etMedicineExpiry.text?.clear()
        }
    }

    private fun loadMedicines() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_MEDICINES, "").orEmpty()
        medicines.clear()
        if (raw.isNotBlank()) {
            medicines.addAll(raw.split("\n").filter { it.isNotBlank() })
        }
    }

    private fun saveMedicines() {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_MEDICINES, medicines.joinToString("\n"))
            .apply()
    }

    private fun getExpiryStatus(expiryDate: String): String {
        return try {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { isLenient = false }
            val expiry = sdf.parse(expiryDate) ?: return "Expiry: $expiryDate"
            val diffDays = TimeUnit.MILLISECONDS.toDays(expiry.time - Date().time)
            when {
                diffDays < 0 -> "EXPIRED ($expiryDate)"
                diffDays <= 30 -> "Expiring soon in $diffDays days ($expiryDate)"
                else -> "Valid until $expiryDate"
            }
        } catch (_: Exception) {
            "Expiry: $expiryDate"
        }
    }

    private fun renderMedicines() {
        binding.containerMedicines.removeAllViews()
        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (12 * density).toInt()

        medicines.forEachIndexed { index, entry ->
            val parts = entry.split("|")
            val name = parts.getOrElse(0) { "" }
            val dosage = parts.getOrElse(1) { "" }
            val expiry = parts.getOrElse(2) { "" }

            val card = MaterialCardView(this).apply {
                radius = 12 * density
                cardElevation = 2 * density
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, marginBottom) }
            }

            val row = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(pad, pad, pad, pad)
            }

            val tvName = TextView(this).apply {
                text = "$name — $dosage"
                textSize = 16f
                setTextColor(ContextCompat.getColor(this@MedicineListActivity, R.color.primary_text))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvExpiry = TextView(this).apply {
                text = getExpiryStatus(expiry)
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@MedicineListActivity, R.color.secondary_text))
                setPadding(0, (4 * density).toInt(), 0, (8 * density).toInt())
            }

            val btnRemove = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = getString(R.string.remove_contact)
                isAllCaps = false
                setOnClickListener {
                    medicines.removeAt(index)
                    saveMedicines()
                    renderMedicines()
                }
            }

            row.addView(tvName)
            row.addView(tvExpiry)
            row.addView(btnRemove)
            card.addView(row)
            binding.containerMedicines.addView(card)
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_medicines"
        private const val KEY_MEDICINES = "medicines_list"
    }
}
