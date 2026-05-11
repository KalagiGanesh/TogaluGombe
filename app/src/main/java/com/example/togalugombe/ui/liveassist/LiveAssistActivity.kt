package com.example.togalugombe.ui.liveassist

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.View
import androidx.viewpager2.widget.ViewPager2
import com.example.togalugombe.R
import com.example.togalugombe.adapter.SceneAdapter
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityLiveAssistBinding
import com.example.togalugombe.ui.BaseActivity
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.tabs.TabLayoutMediator
import java.util.Locale
import kotlin.math.abs

class LiveAssistActivity : BaseActivity(), TextToSpeech.OnInitListener {

    private lateinit var binding: ActivityLiveAssistBinding
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<View>
    private var tts: TextToSpeech? = null
    private var isTtsReady = false
    private var isAutoNarrating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLiveAssistBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup TTS
        tts = TextToSpeech(this, this)

        // Setup Bottom Sheet
        bottomSheetBehavior = BottomSheetBehavior.from(binding.bottomSheetStory.storyBottomSheet)
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN

        // Setup Toolbar
        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        val adapter = SceneAdapter(SampleData.scenes) { scene ->
            showStoryDetails(scene)
        }
        binding.viewPager.adapter = adapter
        
        // Cinematic Page Transformer
        binding.viewPager.setPageTransformer(CinematicPageTransformer())

        // Connecting TabLayout with ViewPager2 (Dots)
        TabLayoutMediator(binding.tabDots, binding.viewPager) { _, _ -> }.attach()

        // Page change listener for narration control
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                stopNarration()
                // Auto hide bottom sheet on swipe
                bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN
                
                if (isAutoNarrating) {
                    narrateCurrentScene()
                }
            }
        })

        binding.fabNarration.setOnClickListener {
            isAutoNarrating = !isAutoNarrating
            if (isAutoNarrating) {
                binding.fabNarration.setImageResource(android.R.drawable.ic_lock_silent_mode_off)
                narrateCurrentScene()
            } else {
                binding.fabNarration.setImageResource(android.R.drawable.ic_btn_speak_now)
                stopNarration()
            }
        }
    }

    private fun showStoryDetails(scene: com.example.togalugombe.model.Scene) {
        binding.bottomSheetStory.apply {
            tvStoryTitle.text = getString(scene.titleResId)
            tvDetailedStory.text = getString(scene.detailedStoryResId)
            tvSignificance.text = getString(scene.significanceResId)
        }
        bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
    }

    private fun narrateCurrentScene() {
        if (!isTtsReady) return
        
        val currentPos = binding.viewPager.currentItem
        val scene = SampleData.scenes[currentPos]
        val textToSpeak = "${getString(scene.titleResId)}. ${getString(scene.descriptionResId)}"
        
        tts?.speak(textToSpeak, TextToSpeech.QUEUE_FLUSH, null, "SceneNarration")
    }

    private fun stopNarration() {
        tts?.stop()
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val lang = if (languageManager.getLanguage() == "kn") {
                Locale("kn", "IN")
            } else {
                Locale.US
            }
            
            val result = tts?.setLanguage(lang)
            if (result != TextToSpeech.LANG_MISSING_DATA && result != TextToSpeech.LANG_NOT_SUPPORTED) {
                isTtsReady = true
            }
        }
    }

    override fun onPause() {
        super.onPause()
        stopNarration()
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }

    // Custom Transformer for cinematic feel
    class CinematicPageTransformer : ViewPager2.PageTransformer {
        override fun transformPage(page: View, position: Float) {
            page.apply {
                val absPos = abs(position)
                
                // Scale effect
                val scale = if (absPos > 1) 0.85f else 1f - absPos * 0.15f
                scaleX = scale
                scaleY = scale
                
                // Alpha fade
                alpha = if (absPos > 1) 0.5f else 1f - absPos * 0.5f
                
                // Rotation for a "theatrical" flip feel
                rotationY = position * -20f
            }
        }
    }
}
