package com.example.togalugombe

import android.content.Intent
import android.os.Bundle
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
}
