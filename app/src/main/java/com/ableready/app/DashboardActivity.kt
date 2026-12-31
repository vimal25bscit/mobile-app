package com.ableready.app

import android.content.Context
import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.ableready.app.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnToggleTheme.setOnClickListener {
            val isNight = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
            AppCompatDelegate.setDefaultNightMode(
                if (isNight) AppCompatDelegate.MODE_NIGHT_NO else AppCompatDelegate.MODE_NIGHT_YES
            )
        }
        binding.btnOpenProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
        binding.btnOpenAssessment.setOnClickListener {
            startActivity(Intent(this, AccessibilityAssessmentActivity::class.java))
        }
        binding.btnOpenPlan.setOnClickListener {
            startActivity(Intent(this, EmergencyPlanActivity::class.java))
        }
        binding.btnOpenGuides.setOnClickListener {
            startActivity(Intent(this, DisasterGuidesActivity::class.java))
        }
        binding.btnOpenGuidelines.setOnClickListener {
            startActivity(Intent(this, SafetyGuidelinesActivity::class.java))
        }
        binding.btnOpenChecklist.setOnClickListener {
            startActivity(Intent(this, ChecklistActivity::class.java))
        }
        binding.btnOpenEvacuation.setOnClickListener {
            startActivity(Intent(this, EvacuationActivity::class.java))
        }
        binding.btnOpenShelters.setOnClickListener {
            startActivity(Intent(this, SheltersActivity::class.java))
        }
        binding.btnOpenContacts.setOnClickListener {
            startActivity(Intent(this, EmergencyContactsActivity::class.java))
        }
        binding.btnOpenMedical.setOnClickListener {
            startActivity(Intent(this, MedicalDetailsActivity::class.java))
        }
        binding.btnOpenMedicines.setOnClickListener {
            startActivity(Intent(this, MedicineListActivity::class.java))
        }
        binding.btnOpenSupplies.setOnClickListener {
            startActivity(Intent(this, SuppliesChecklistActivity::class.java))
        }
        binding.btnOpenDisabilitySafety.setOnClickListener {
            startActivity(Intent(this, DisabilitySafetyActivity::class.java))
        }
        binding.btnOpenCommunication.setOnClickListener {
            startActivity(Intent(this, CommunicationSupportActivity::class.java))
        }
        binding.btnOpenCaregiver.setOnClickListener {
            startActivity(Intent(this, CaregiverActivity::class.java))
        }
        binding.btnOpenSafetyTips.setOnClickListener {
            startActivity(Intent(this, SafetyTipsActivity::class.java))
        }
        binding.btnOpenQuiz.setOnClickListener {
            startActivity(Intent(this, QuizActivity::class.java))
        }
        binding.btnOpenReminders.setOnClickListener {
            startActivity(Intent(this, RemindersActivity::class.java))
        }
        binding.btnOpenPersonalizedEvac.setOnClickListener {
            startActivity(Intent(this, PersonalizedEvacuationActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        updatePreparednessProgress()
    }

    private fun updatePreparednessProgress() {
        val profilePrefs = getSharedPreferences("ableready_profile", Context.MODE_PRIVATE)
        val assessPrefs = getSharedPreferences("ableready_accessibility_assessment", Context.MODE_PRIVATE)

        val hasProfile = !profilePrefs.getString("name", "").isNullOrBlank()
        val hasPhone = !profilePrefs.getString("phone", "").isNullOrBlank()
        val hasAssessment = assessPrefs.contains("mobility") || assessPrefs.contains("communication")

        var percent = 20
        if (hasProfile) percent += 30
        if (hasPhone) percent += 20
        if (hasAssessment) percent += 30

        binding.progressPreparedness.progress = percent
        binding.tvProgressPercent.text = "$percent% complete"
    }
}
