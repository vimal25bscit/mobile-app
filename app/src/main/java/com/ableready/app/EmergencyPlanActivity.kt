package com.ableready.app

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityEmergencyPlanBinding

class EmergencyPlanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmergencyPlanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyPlanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvPlanBody.text = EmergencyPlanGenerator.generateFromPreferences(this)

        binding.btnEditAssessment.setOnClickListener {
            finish()
        }
    }
}
