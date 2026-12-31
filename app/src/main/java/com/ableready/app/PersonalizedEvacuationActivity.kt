package com.ableready.app

import android.content.Context
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityPersonalizedEvacuationBinding
import com.google.android.material.checkbox.MaterialCheckBox

class PersonalizedEvacuationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPersonalizedEvacuationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPersonalizedEvacuationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val items = PersonalizedEvacuationProvider.getChecklistItems(this)

        items.forEach { (key, label) ->
            val cb = MaterialCheckBox(this).apply {
                text = label
                isChecked = prefs.getBoolean(key, false)
                setOnCheckedChangeListener { _, isChecked ->
                    prefs.edit().putBoolean(key, isChecked).apply()
                }
            }
            binding.containerPersonalizedEvac.addView(cb)
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_personalized_evac"
    }
}
