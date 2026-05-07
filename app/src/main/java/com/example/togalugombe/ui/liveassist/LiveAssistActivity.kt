package com.example.togalugombe.ui.liveassist

import android.os.Bundle
import com.example.togalugombe.adapter.SceneAdapter
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityLiveAssistBinding
import com.example.togalugombe.ui.BaseActivity
import com.google.android.material.tabs.TabLayoutMediator

class LiveAssistActivity : BaseActivity() {

    private lateinit var binding: ActivityLiveAssistBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLiveAssistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup Toolbar
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        val adapter = SceneAdapter(SampleData.scenes)
        binding.viewPager.adapter = adapter

        // Connecting TabLayout with ViewPager2 (Dots)
        TabLayoutMediator(binding.tabDots, binding.viewPager) { _, _ -> }.attach()
    }
}
