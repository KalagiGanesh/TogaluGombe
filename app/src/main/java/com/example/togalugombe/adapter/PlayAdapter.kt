package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.togalugombe.R
import com.example.togalugombe.databinding.ItemPlayBinding
import com.example.togalugombe.model.Epic

class PlayAdapter(private val epics: List<Epic>, private val onPlaySelected: (Epic) -> Unit) :
    RecyclerView.Adapter<PlayAdapter.PlayViewHolder>() {

    class PlayViewHolder(val binding: ItemPlayBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlayViewHolder {
        val binding = ItemPlayBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlayViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlayViewHolder, position: Int) {
        val epic = epics[position]
        val context = holder.itemView.context
        holder.binding.apply {
            tvPlayTitle.text = context.getString(epic.titleResId)
            tvPlaySubtitle.text = context.getString(epic.subtitleResId)
            tvPlayDuration.text = context.getString(R.string.play_duration_format, context.getString(epic.durationResId))
            ivPlayHero.setImageResource(epic.heroResId)
            ivPlayIcon.setImageResource(epic.iconResId)
            
            root.setOnClickListener {
                if (epic.isLive) {
                    onPlaySelected(epic)
                }
            }
            
            // Subtle entry animation
            root.alpha = 0f
            root.translationY = 50f
            root.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(400)
                .setStartDelay(position * 100L)
                .start()
        }
    }

    override fun getItemCount() = epics.size
}
