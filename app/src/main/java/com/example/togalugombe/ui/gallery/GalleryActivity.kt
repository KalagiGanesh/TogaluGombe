package com.example.togalugombe.ui.gallery

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.GridLayoutManager
import com.example.togalugombe.adapter.PuppetAdapter
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityGalleryBinding
import com.example.togalugombe.ui.BaseActivity
import com.example.togalugombe.ui.detail.DetailActivity

class GalleryActivity : BaseActivity() {

    private lateinit var binding: ActivityGalleryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGalleryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        val adapter = PuppetAdapter(SampleData.puppets) { puppet ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("PUPPET_DATA", puppet)
            startActivity(intent)
        }

        binding.rvGallery.layoutManager = GridLayoutManager(this, 2)
        binding.rvGallery.adapter = adapter
    }
}
