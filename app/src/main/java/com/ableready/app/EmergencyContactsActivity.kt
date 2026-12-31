package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityEmergencyContactsBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class EmergencyContactsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEmergencyContactsBinding
    private val contacts = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadContacts()
        renderContacts()

        binding.btnAddContact.setOnClickListener {
            val name = binding.etContactName.text?.toString()?.trim().orEmpty()
            val relation = binding.etContactRelation.text?.toString()?.trim().orEmpty()
            val phone = binding.etContactPhone.text?.toString()?.trim().orEmpty()
            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val entry = "$name|${relation.ifBlank { "Emergency Contact" }}|$phone"
            contacts.add(entry)
            saveContacts()
            renderContacts()

            binding.etContactName.text?.clear()
            binding.etContactRelation.text?.clear()
            binding.etContactPhone.text?.clear()
        }
    }

    private fun loadContacts() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_CONTACTS, "").orEmpty()
        contacts.clear()
        if (raw.isNotBlank()) {
            contacts.addAll(raw.split("\n").filter { it.isNotBlank() })
        }
    }

    private fun saveContacts() {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_CONTACTS, contacts.joinToString("\n"))
            .apply()
    }

    private fun renderContacts() {
        binding.containerContacts.removeAllViews()
        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (12 * density).toInt()

        contacts.forEachIndexed { index, entry ->
            val parts = entry.split("|")
            val name = parts.getOrElse(0) { "" }
            val relation = parts.getOrElse(1) { "" }
            val phone = parts.getOrElse(2) { "" }

            val card = MaterialCardView(this).apply {
                radius = 12 * density
                cardElevation = 2 * density
                layoutParams = LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
                ).apply { setMargins(0, 0, 0, marginBottom) }
            }

            val row = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                setPadding(pad, pad, pad, pad)
            }

            val tvName = TextView(this).apply {
                text = "$name ($relation)"
                textSize = 16f
                setTextColor(ContextCompat.getColor(this@EmergencyContactsActivity, R.color.primary_text))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvPhone = TextView(this).apply {
                text = phone
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@EmergencyContactsActivity, R.color.secondary_text))
                setPadding(0, (4 * density).toInt(), 0, (8 * density).toInt())
            }

            val btnRemove = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = getString(R.string.remove_contact)
                isAllCaps = false
                setOnClickListener {
                    contacts.removeAt(index)
                    saveContacts()
                    renderContacts()
                }
            }

            row.addView(tvName)
            row.addView(tvPhone)
            row.addView(btnRemove)
            card.addView(row)
            binding.containerContacts.addView(card)
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_contacts"
        private const val KEY_CONTACTS = "contacts_list"
    }
}
