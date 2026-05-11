package com.example.togalugombe.ui.detail

import android.os.Build
import android.os.Bundle
import com.bumptech.glide.Glide
import com.example.togalugombe.R
import com.example.togalugombe.databinding.ActivityDetailBinding
import com.example.togalugombe.model.Puppet
import com.example.togalugombe.ui.BaseActivity

class DetailActivity : BaseActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        // Handle Puppet Data logic
        val puppet = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getSerializableExtra("PUPPET_DATA", Puppet::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("PUPPET_DATA") as? Puppet
        }

        puppet?.let {
            binding.tvDetailName.text = getString(it.nameResId)
            binding.tvDetailRole.text = getString(R.string.role_format, getString(it.roleResId))
            binding.tvDetailDescription.text = getString(it.descriptionResId)
            binding.tvDetailSymbolism.text = getString(it.symbolismResId)
            binding.tvDetailedExplanation.text = getString(it.detailedExplanationResId)
            
            Glide.with(this)
                .load(it.imageResId)
                .fitCenter()
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.ivDetailImage)
        }
    }
}
