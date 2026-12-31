package com.ableready.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityEmergencyPlanBinding

class EmergencyPlanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmergencyPlanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyPlanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val planText = EmergencyPlanGenerator.generateFromPreferences(this)
        binding.tvPlanBody.text = planText

        binding.btnDownloadPdf.setOnClickListener {
            val ok = EmergencyPlanPdfExporter.exportToPdf(this, planText)
            val msg = if (ok) getString(R.string.pdf_saved) else getString(R.string.pdf_failed)
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
        }

        binding.btnEditAssessment.setOnClickListener {
            finish()
        }
    }
}
