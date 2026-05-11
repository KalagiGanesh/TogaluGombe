package com.example.togalugombe

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import com.example.togalugombe.databinding.ActivityMainBinding
import com.example.togalugombe.ui.BaseActivity
import com.example.togalugombe.ui.liveassist.PlaySelectionActivity
import com.example.togalugombe.ui.gallery.GalleryActivity
import com.example.togalugombe.ui.history.HistoryActivity
import com.example.togalugombe.ui.artist.ArtistConnectActivity
import com.example.togalugombe.ui.scan.ScanActivity

class MainActivity : BaseActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
        startEntranceAnimations()
    }

    private fun setupClickListeners() {
        binding.btnLiveAssist.setOnClickListener {
            startActivity(Intent(this, PlaySelectionActivity::class.java))
        }

        binding.btnPuppetGallery.setOnClickListener {
            startActivity(Intent(this, GalleryActivity::class.java))
        }

        binding.btnScanPuppet.setOnClickListener {
            startActivity(Intent(this, ScanActivity::class.java))
        }

        binding.btnArtistConnect.setOnClickListener {
            startActivity(Intent(this, ArtistConnectActivity::class.java))
        }

        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }
    }

    private fun startEntranceAnimations() {
        // Dramatic fade in for the Hero section
        binding.appBarLayout.alpha = 0f
        binding.appBarLayout.animate().alpha(1f).setDuration(1000).start()

        // Subtle scale animation for the title
        binding.tvAppTitle.scaleX = 0.9f
        binding.tvAppTitle.scaleY = 0.9f
        binding.tvAppTitle.animate()
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(1200)
            .setInterpolator(android.view.animation.OvershootInterpolator())
            .start()

        // Layout animation for the grid items
        val controller = AnimationUtils.loadLayoutAnimation(this, R.anim.layout_animation_fall_down)
        (binding.btnLiveAssist.parent as android.view.ViewGroup).layoutAnimation = controller
    }
}
