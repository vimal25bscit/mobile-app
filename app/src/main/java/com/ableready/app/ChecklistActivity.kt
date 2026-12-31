package com.ableready.app

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityChecklistBinding
import com.google.android.material.checkbox.MaterialCheckBox

class ChecklistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityChecklistBinding
    private val checkBoxes = mutableListOf<MaterialCheckBox>()

    private val items = listOf(
        "item_water" to "3-day supply of drinking water",
        "item_food" to "Non-perishable food & manual can opener",
        "item_meds" to "7-day supply of critical medications",
        "item_first_aid" to "First-aid kit & hygiene supplies",
        "item_flashlight" to "Flashlight, whistle & spare batteries",
        "item_power_bank" to "Charged power bank for phone/medical devices",
        "item_docs" to "Waterproof copies of IDs & emergency contacts",
        "item_mobility" to "Backup mobility/hearing/vision aids ready"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChecklistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        items.forEach { (key, label) ->
            val cb = MaterialCheckBox(this).apply {
                text = label
                isChecked = prefs.getBoolean(key, false)
                setOnCheckedChangeListener { _, isChecked ->
                    prefs.edit().putBoolean(key, isChecked).apply()
                    updateProgress()
                }
            }
            checkBoxes.add(cb)
            binding.containerChecklist.addView(cb)
        }

        binding.btnResetChecklist.setOnClickListener {
            val editor = prefs.edit()
            items.forEach { (key, _) -> editor.putBoolean(key, false) }
            editor.apply()
            checkBoxes.forEach { it.isChecked = false }
            updateProgress()
        }

        updateProgress()
    }

    private fun updateProgress() {
        val completed = checkBoxes.count { it.isChecked }
        val total = items.size
        val percent = if (total > 0) (completed * 100) / total else 0
        binding.progressChecklist.progress = percent
        binding.tvChecklistStatus.text = "$completed of $total items ready ($percent%)"
    }

    companion object {
        private const val PREFS_NAME = "ableready_checklist"
    }
}
