package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.togalugombe.databinding.ItemPuppetBinding
import com.example.togalugombe.model.Puppet

class PuppetAdapter(
    private val puppets: List<Puppet>,
    private val onItemClick: (Puppet) -> Unit
) : RecyclerView.Adapter<PuppetAdapter.PuppetViewHolder>() {

    class PuppetViewHolder(val binding: ItemPuppetBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PuppetViewHolder {
        val binding = ItemPuppetBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PuppetViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PuppetViewHolder, position: Int) {
        val puppet = puppets[position]
        val context = holder.itemView.context

        holder.binding.tvPuppetName.text = context.getString(puppet.nameResId)

        // Clear any stale color filters
        holder.binding.ivPuppet.colorFilter = null

        Glide.with(holder.binding.ivPuppet.context)
            .load(puppet.imageResId)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .centerCrop()
            .into(holder.binding.ivPuppet)

        holder.itemView.setOnClickListener {
            // Subtle click animation
            holder.itemView.animate()
                .scaleX(0.95f)
                .scaleY(0.95f)
                .setDuration(100)
                .withEndAction {
                    holder.itemView.animate().scaleX(1f).scaleY(1f).setDuration(100).start()
                    onItemClick(puppet)
                }
                .start()
        }
        
        // Entry animation
        holder.itemView.alpha = 0f
        holder.itemView.scaleX = 0.8f
        holder.itemView.scaleY = 0.8f
        holder.itemView.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(500)
            .setStartDelay(position * 50L)
            .start()
    }

    override fun getItemCount(): Int = puppets.size
}