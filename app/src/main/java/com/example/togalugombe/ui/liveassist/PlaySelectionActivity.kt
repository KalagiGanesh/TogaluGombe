package com.example.togalugombe.ui.liveassist

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.togalugombe.adapter.PlayAdapter
import com.example.togalugombe.data.SampleData
import com.example.togalugombe.databinding.ActivityPlaySelectionBinding
import com.example.togalugombe.ui.BaseActivity

class PlaySelectionActivity : BaseActivity() {

    private lateinit var binding: ActivityPlaySelectionBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlaySelectionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener {
            finish()
        }
        
        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }

        binding.rvPlays.layoutManager = LinearLayoutManager(this)
        binding.rvPlays.adapter = PlayAdapter(SampleData.epics) { epic ->
            val intent = Intent(this, LiveAssistActivity::class.java)
            intent.putExtra("PLAY_NAME", getString(epic.titleResId))
            startActivity(intent)
        }
    }
}
