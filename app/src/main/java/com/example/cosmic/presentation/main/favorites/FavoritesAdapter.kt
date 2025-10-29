package com.example.cosmic.presentation.main.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cosmic.databinding.ItemFavoriteBinding
import com.example.cosmic.domain.model.get_planet.PlanetDetail

class FavoritesAdapter(private val planetItems: List<PlanetDetail>,
                       private val onItemClick:(planet_data_id: String,planet_name: String)-> Unit,
                       private val onItemClickLike:(planet_id: String)->Unit
    ): RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {
        return FavoriteViewHolder(ItemFavoriteBinding.inflate(LayoutInflater.from(parent.context)))
    }

    override fun onBindViewHolder(
        holder: FavoriteViewHolder,
        position: Int
    ) {
        holder.bind(planetItems[position])
    }

    override fun getItemCount(): Int {
        return planetItems.size
    }


    inner class FavoriteViewHolder(private val binding: ItemFavoriteBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(planetDetail: PlanetDetail){
            binding.planetNametv.text=planetDetail.name
            binding.planetTitleTv.text=planetDetail.title
            Glide.with(binding.root).load(planetDetail.image).into(binding.image)
            binding.favoriteBtn.setOnClickListener {
                onItemClickLike(planetDetail.id)
            }
            binding.toDetailsContainer.setOnClickListener {
                onItemClick(planetDetail.planet_data_id,planetDetail.name)
            }
        }
    }

}