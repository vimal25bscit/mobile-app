package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityMedicalDetailsBinding

class MedicalDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMedicalDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMedicalDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        binding.etAllergies.setText(prefs.getString(KEY_ALLERGIES, ""))
        binding.etConditions.setText(prefs.getString(KEY_CONDITIONS, ""))
        binding.etMedications.setText(prefs.getString(KEY_MEDICATIONS, ""))
        binding.etDoctorContact.setText(prefs.getString(KEY_DOCTOR, ""))

        binding.btnSaveMedical.setOnClickListener {
            prefs.edit()
                .putString(KEY_ALLERGIES, binding.etAllergies.text?.toString()?.trim().orEmpty())
                .putString(KEY_CONDITIONS, binding.etConditions.text?.toString()?.trim().orEmpty())
                .putString(KEY_MEDICATIONS, binding.etMedications.text?.toString()?.trim().orEmpty())
                .putString(KEY_DOCTOR, binding.etDoctorContact.text?.toString()?.trim().orEmpty())
                .apply()
            Toast.makeText(this, getString(R.string.medical_saved), Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_medical"
        private const val KEY_ALLERGIES = "allergies"
        private const val KEY_CONDITIONS = "conditions"
        private const val KEY_MEDICATIONS = "medications"
        private const val KEY_DOCTOR = "doctor"
    }
}
