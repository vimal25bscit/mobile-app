package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityCaregiverBinding

class CaregiverActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCaregiverBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCaregiverBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        binding.etCaregiverName.setText(prefs.getString(KEY_NAME, ""))
        binding.etCaregiverPhone.setText(prefs.getString(KEY_PHONE, ""))
        binding.etCaregiverAvailability.setText(prefs.getString(KEY_AVAILABILITY, ""))
        binding.etCaregiverInstructions.setText(prefs.getString(KEY_INSTRUCTIONS, ""))

        binding.btnSaveCaregiver.setOnClickListener {
            prefs.edit()
                .putString(KEY_NAME, binding.etCaregiverName.text?.toString()?.trim().orEmpty())
                .putString(KEY_PHONE, binding.etCaregiverPhone.text?.toString()?.trim().orEmpty())
                .putString(KEY_AVAILABILITY, binding.etCaregiverAvailability.text?.toString()?.trim().orEmpty())
                .putString(KEY_INSTRUCTIONS, binding.etCaregiverInstructions.text?.toString()?.trim().orEmpty())
                .apply()
            Toast.makeText(this, getString(R.string.caregiver_saved), Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_caregiver"
        private const val KEY_NAME = "name"
        private const val KEY_PHONE = "phone"
        private const val KEY_AVAILABILITY = "availability"
        private const val KEY_INSTRUCTIONS = "instructions"
    }
}
