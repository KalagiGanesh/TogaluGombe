package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.togalugombe.R
import com.example.togalugombe.databinding.ItemArtistBinding

class PlayAdapter(private val plays: List<String>, private val onPlaySelected: (String) -> Unit) :
    RecyclerView.Adapter<PlayAdapter.PlayViewHolder>() {

    class PlayViewHolder(val binding: ItemArtistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlayViewHolder {
        val binding = ItemArtistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlayViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlayViewHolder, position: Int) {
        val play = plays[position]
        val context = holder.itemView.context
        holder.binding.apply {
            tvArtistName.text = play
            tvArtistLocation.text = context.getString(R.string.traditional_play)
            tvArtistContact.text = context.getString(R.string.play_duration)
            btnBookWorkshop.text = context.getString(R.string.select_play)
            btnBookWorkshop.setOnClickListener {
                onPlaySelected(play)
            }
        }
    }

    override fun getItemCount() = plays.size
}
