package com.example.togalugombe.ui.history

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.annotation.OptIn
import androidx.media3.common.MediaItem
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import com.example.togalugombe.R
import com.example.togalugombe.databinding.ActivityHistoryBinding
import com.example.togalugombe.ui.BaseActivity

class HistoryActivity : BaseActivity() {

    private lateinit var binding: ActivityHistoryBinding
    private var player: ExoPlayer? = null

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
        initializePlayer()
    }

    private fun setupVideoLink() {
        binding.btnWatchHistoryVideo.setOnClickListener {
            val videoUrl = "https://www.youtube.com/watch?v=KXcRnAJT5R8"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
            startActivity(intent)
        }
    }

    @OptIn(UnstableApi::class)
    private fun initializePlayer() {
        player = ExoPlayer.Builder(this).build()
        binding.playerView.player = player

        // Load video from res/raw/puppet_making.mp4
        val rawUri = Uri.parse("android.resource://${packageName}/${R.raw.puppet_making}")
        val mediaItem = MediaItem.fromUri(rawUri)
        player?.setMediaItem(mediaItem)
        player?.prepare()
    }

    override fun onPause() {
        super.onPause()
        player?.pause()
    }

    override fun onStop() {
        super.onStop()
        player?.stop()
    }

    override fun onDestroy() {
        super.onDestroy()
        player?.release()
        player = null
    }
}
