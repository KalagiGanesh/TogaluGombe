package com.example.togalugombe.ui.history

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import com.example.togalugombe.databinding.ActivityHistoryBinding
import com.example.togalugombe.ui.BaseActivity

class HistoryActivity : BaseActivity() {

    private lateinit var binding: ActivityHistoryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        setupVideoLink()
    }

    private fun setupVideoLink() {
        // Open YouTube video via Intent when button is clicked
        binding.btnWatchHistoryVideo.setOnClickListener {
            val videoUrl = "https://www.youtube.com/watch?v=KXcRnAJT5R8"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
            startActivity(intent)
        }
    }
}
