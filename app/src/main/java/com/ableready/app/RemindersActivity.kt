package com.ableready.app

import android.content.Context
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.ableready.app.databinding.ActivityRemindersBinding
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView

class RemindersActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRemindersBinding
    private val reminders = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRemindersBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadReminders()
        renderReminders()

        binding.btnAddReminder.setOnClickListener {
            val title = binding.etReminderTitle.text?.toString()?.trim().orEmpty()
            val schedule = binding.etReminderSchedule.text?.toString()?.trim().orEmpty()
            if (title.isEmpty()) {
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val entry = "$title|${schedule.ifBlank { "Monthly" }}"
            reminders.add(entry)
            saveReminders()
            renderReminders()

            binding.etReminderTitle.text?.clear()
            binding.etReminderSchedule.text?.clear()
        }
    }

    private fun loadReminders() {
        val prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY_REMINDERS, null)
        reminders.clear()
        if (raw == null) {
            reminders.addAll(
                listOf(
                    "Check medicine expiry dates|Monthly",
                    "Test flashlight & radio batteries|Every 3 months",
                    "Review emergency contacts & plan|Every 6 months"
                )
            )
            saveReminders()
        } else if (raw.isNotBlank()) {
            reminders.addAll(raw.split("\n").filter { it.isNotBlank() })
        }
    }

    private fun saveReminders() {
        getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .edit()
            .putString(KEY_REMINDERS, reminders.joinToString("\n"))
            .apply()
    }

    private fun renderReminders() {
        binding.containerReminders.removeAllViews()
        val density = resources.displayMetrics.density
        val pad = (16 * density).toInt()
        val marginBottom = (12 * density).toInt()

        reminders.forEachIndexed { index, entry ->
            val parts = entry.split("|")
            val title = parts.getOrElse(0) { "" }
            val schedule = parts.getOrElse(1) { "" }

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

            val tvTitle = TextView(this).apply {
                text = title
                textSize = 16f
                setTextColor(ContextCompat.getColor(this@RemindersActivity, R.color.primary_text))
                setTypeface(typeface, android.graphics.Typeface.BOLD)
            }

            val tvSchedule = TextView(this).apply {
                text = "Schedule: $schedule"
                textSize = 14f
                setTextColor(ContextCompat.getColor(this@RemindersActivity, R.color.secondary_text))
                setPadding(0, (4 * density).toInt(), 0, (8 * density).toInt())
            }

            val btnRemove = MaterialButton(this, null, com.google.android.material.R.attr.materialButtonOutlinedStyle).apply {
                text = getString(R.string.remove_contact)
                isAllCaps = false
                setOnClickListener {
                    reminders.removeAt(index)
                    saveReminders()
                    renderReminders()
                }
            }

            row.addView(tvTitle)
            row.addView(tvSchedule)
            row.addView(btnRemove)
            card.addView(row)
            binding.containerReminders.addView(card)
        }
    }

    companion object {
        private const val PREFS_NAME = "ableready_reminders"
        private const val KEY_REMINDERS = "reminders_list"
    }
}
