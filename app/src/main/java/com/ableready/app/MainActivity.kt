package com.ableready.app

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ableready.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvWelcomeTitle.text = getString(R.string.welcome_title)
        binding.tvWelcomeSubtitle.text = getString(R.string.welcome_subtitle)

        binding.btnGetStarted.setOnClickListener {
            Toast.makeText(this, getString(R.string.get_started), Toast.LENGTH_SHORT).show()
        }
    }
}
