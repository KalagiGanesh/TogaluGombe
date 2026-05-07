package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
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
        holder.binding.apply {
            tvArtistName.text = artist.name
            tvArtistLocation.text = artist.location
            tvArtistContact.text = artist.contact
            btnBookWorkshop.setOnClickListener {
                Toast.makeText(root.context, "Booking request sent to ${artist.name}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount() = artists.size
}
