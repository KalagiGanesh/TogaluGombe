package com.example.togalugombe.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.togalugombe.R
import com.example.togalugombe.databinding.ItemSceneBinding
import com.example.togalugombe.model.Scene

class SceneAdapter(
    private val scenes: List<Scene>,
    private val onSceneClick: (Scene) -> Unit
) : RecyclerView.Adapter<SceneAdapter.SceneViewHolder>() {

    class SceneViewHolder(val binding: ItemSceneBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SceneViewHolder {
        val binding = ItemSceneBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SceneViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SceneViewHolder, position: Int) {
        val scene = scenes[position]
        val context = holder.itemView.context
        holder.binding.apply {
            tvSceneNumber.text = context.getString(R.string.scene_format, position + 1)
            tvSceneTitle.text = context.getString(scene.titleResId)
            tvSceneDescription.text = context.getString(scene.descriptionResId)
            
            Glide.with(context)
                .load(scene.imageResId)
                .centerCrop()
                .into(ivScene)

            root.setOnClickListener {
                onSceneClick(scene)
            }
        }
    }

    override fun getItemCount(): Int = scenes.size
}
