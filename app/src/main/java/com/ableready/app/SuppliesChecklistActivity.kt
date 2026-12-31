package com.ableready.app

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivitySuppliesChecklistBinding
import com.google.android.material.checkbox.MaterialCheckBox

class SuppliesChecklistActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySuppliesChecklistBinding
    private val checkBoxes = mutableListOf<MaterialCheckBox>()

    private val supplies = listOf(
        "sup_water_bottles" to "Bottled water (1 gallon per person per day)",
        "sup_canned_food" to "Canned / dry food & manual can opener",
        "sup_radio" to "Battery-powered or hand-crank weather radio",
        "sup_blankets" to "Emergency thermal blankets & warm clothing",
        "sup_masks" to "Dust masks, gloves & sanitation wipes",
        "sup_multi_tool" to "Multi-tool, duct tape & plastic sheeting",
        "sup_cash" to "Emergency cash in small denominations",
        "sup_charger" to "Solar / portable power bank & charging cables"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuppliesChecklistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

        supplies.forEach { (key, label) ->
            val cb = MaterialCheckBox(this).apply {
                text = label
                isChecked = prefs.getBoolean(key, false)
                setOnCheckedChangeListener { _, isChecked ->
                    prefs.edit().putBoolean(key, isChecked).apply()
                    updateProgress()
                }
            }
            checkBoxes.add(cb)
            binding.containerSupplies.addView(cb)
        }

        binding.btnResetSupplies.setOnClickListener {
            val editor = prefs.edit()
            supplies.forEach { (key, _) -> editor.putBoolean(key, false) }
            editor.apply()
            checkBoxes.forEach { it.isChecked = false }
            updateProgress()
        }

        updateProgress()
    }

    private fun updateProgress() {
        val completed = checkBoxes.count { it.isChecked }
        val total = supplies.size
        val percent = if (total > 0) (completed * 100) / total else 0
        binding.progressSupplies.progress = percent
        binding.tvSuppliesStatus.text = "$completed of $total supplies packed ($percent%)"
    }

    companion object {
        private const val PREFS_NAME = "ableready_supplies"
    }
}
