package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityProfileBinding

class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        binding.etProfileName.setText(prefs.getString(KEY_NAME, ""))
        binding.etProfilePhone.setText(prefs.getString(KEY_PHONE, ""))
        binding.etBloodGroup.setText(prefs.getString(KEY_BLOOD_GROUP, ""))
        binding.etAddress.setText(prefs.getString(KEY_ADDRESS, ""))
        binding.etAccessibilityNotes.setText(prefs.getString(KEY_NOTES, ""))

        binding.btnSaveProfile.setOnClickListener {
            prefs.edit()
                .putString(KEY_NAME, binding.etProfileName.text?.toString()?.trim().orEmpty())
                .putString(KEY_PHONE, binding.etProfilePhone.text?.toString()?.trim().orEmpty())
                .putString(KEY_BLOOD_GROUP, binding.etBloodGroup.text?.toString()?.trim().orEmpty())
                .putString(KEY_ADDRESS, binding.etAddress.text?.toString()?.trim().orEmpty())
                .putString(KEY_NOTES, binding.etAccessibilityNotes.text?.toString()?.trim().orEmpty())
                .apply()
            Toast.makeText(this, getString(R.string.profile_saved), Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_profile"
        private const val KEY_NAME = "name"
        private const val KEY_PHONE = "phone"
        private const val KEY_BLOOD_GROUP = "blood_group"
        private const val KEY_ADDRESS = "address"
        private const val KEY_NOTES = "notes"
    }
}
