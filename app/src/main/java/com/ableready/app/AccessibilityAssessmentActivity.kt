package com.ableready.app

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityAccessibilityAssessmentBinding

class AccessibilityAssessmentActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAccessibilityAssessmentBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAccessibilityAssessmentBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        binding.cbMobility.isChecked = prefs.getBoolean(KEY_MOBILITY, false)
        binding.cbHearing.isChecked = prefs.getBoolean(KEY_HEARING, false)
        binding.cbVision.isChecked = prefs.getBoolean(KEY_VISION, false)
        binding.cbMedicalDevice.isChecked = prefs.getBoolean(KEY_MEDICAL_DEVICE, false)
        binding.cbMedication.isChecked = prefs.getBoolean(KEY_MEDICATION, false)
        binding.etCommunicationPref.setText(prefs.getString(KEY_COMMUNICATION, ""))
        binding.etAssessmentNotes.setText(prefs.getString(KEY_NOTES, ""))

        binding.btnSubmitAssessment.setOnClickListener {
            prefs.edit()
                .putBoolean(KEY_MOBILITY, binding.cbMobility.isChecked)
                .putBoolean(KEY_HEARING, binding.cbHearing.isChecked)
                .putBoolean(KEY_VISION, binding.cbVision.isChecked)
                .putBoolean(KEY_MEDICAL_DEVICE, binding.cbMedicalDevice.isChecked)
                .putBoolean(KEY_MEDICATION, binding.cbMedication.isChecked)
                .putString(KEY_COMMUNICATION, binding.etCommunicationPref.text?.toString()?.trim().orEmpty())
                .putString(KEY_NOTES, binding.etAssessmentNotes.text?.toString()?.trim().orEmpty())
                .apply()
            Toast.makeText(this, getString(R.string.assessment_saved), Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, EmergencyPlanActivity::class.java))
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_accessibility_assessment"
        private const val KEY_MOBILITY = "mobility"
        private const val KEY_HEARING = "hearing"
        private const val KEY_VISION = "vision"
        private const val KEY_MEDICAL_DEVICE = "medical_device"
        private const val KEY_MEDICATION = "medication"
        private const val KEY_COMMUNICATION = "communication"
        private const val KEY_NOTES = "notes"
    }
}
