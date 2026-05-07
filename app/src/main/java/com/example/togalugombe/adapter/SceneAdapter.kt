package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.togalugombe.databinding.ItemSceneBinding
import com.example.togalugombe.model.Scene

class SceneAdapter(private val scenes: List<Scene>) : RecyclerView.Adapter<SceneAdapter.SceneViewHolder>() {

    class SceneViewHolder(val binding: ItemSceneBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SceneViewHolder {
        val binding = ItemSceneBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SceneViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SceneViewHolder, position: Int) {
        val scene = scenes[position]
        holder.binding.tvSceneTitle.text = scene.title
        holder.binding.tvSceneDescription.text = scene.description
        
        Glide.with(holder.itemView.context)
            .load(scene.imageResId) // Updated from imageUrl
            .into(holder.binding.ivScene)
    }

    override fun getItemCount(): Int = scenes.size
}
