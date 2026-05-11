package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.togalugombe.databinding.ItemArtistBinding
import com.example.togalugombe.model.Artist

class ArtistAdapter(private val artists: List<Artist>) :
    RecyclerView.Adapter<ArtistAdapter.ArtistViewHolder>() {

    class ArtistViewHolder(val binding: ItemArtistBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArtistViewHolder {
        val binding = ItemArtistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ArtistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ArtistViewHolder, position: Int) {
        val artist = artists[position]
        val context = holder.itemView.context
        holder.binding.apply {
            tvArtistName.text = context.getString(artist.nameResId)
            tvArtistSpecialty.text = context.getString(artist.specialtyResId)
            tvArtistLocation.text = context.getString(artist.locationResId)
            
            Glide.with(context)
                .load(artist.imageResId)
                .centerCrop()
                .into(ivArtistPhoto)

            btnBookWorkshop.setOnClickListener {
                Toast.makeText(context, "Booking request sent to ${context.getString(artist.nameResId)}", Toast.LENGTH_SHORT).show()
            }

            btnWhatsApp.setOnClickListener {
                Toast.makeText(context, "Opening WhatsApp for ${context.getString(artist.nameResId)}", Toast.LENGTH_SHORT).show()
            }

            btnCall.setOnClickListener {
                Toast.makeText(context, "Calling ${context.getString(artist.nameResId)}", Toast.LENGTH_SHORT).show()
            }

            // Entry animation
            root.alpha = 0f
            root.translationX = 100f
            root.animate()
                .alpha(1f)
                .translationX(0f)
                .setDuration(500)
                .setStartDelay(position * 100L)
                .start()
        }
    }

    override fun getItemCount() = artists.size
}
