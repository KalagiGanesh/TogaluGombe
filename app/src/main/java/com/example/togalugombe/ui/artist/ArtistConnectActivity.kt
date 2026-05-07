package com.example.togalugombe.ui.artist

import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.togalugombe.adapter.ArtistAdapter
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityArtistConnectBinding
import com.example.togalugombe.ui.BaseActivity

class ArtistConnectActivity : BaseActivity() {

    private lateinit var binding: ActivityArtistConnectBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityArtistConnectBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        binding.rvArtists.layoutManager = LinearLayoutManager(this)
        binding.rvArtists.adapter = ArtistAdapter(SampleData.artists)
    }
}
