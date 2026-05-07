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

        holder.binding.tvPuppetName.text = puppet.name

        // ✅ Senior Fix: Clear any stale color filters (tints) that might be applied to reused views
        holder.binding.ivPuppet.colorFilter = null

        Glide.with(holder.binding.ivPuppet.context)
            .load(puppet.imageResId)
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.stat_notify_error)
            .into(holder.binding.ivPuppet)

        holder.itemView.setOnClickListener {
            onItemClick(puppet)
        }
    }

    override fun getItemCount(): Int = puppets.size
}