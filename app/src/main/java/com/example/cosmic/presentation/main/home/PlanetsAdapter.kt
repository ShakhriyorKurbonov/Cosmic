package com.example.cosmic.presentation.main.home

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.cosmic.R
import com.example.cosmic.databinding.ItemPlanetBinding
import com.example.cosmic.domain.model.get_planet.PlanetListItem

class PlanetsAdapter(private val planetList: List<PlanetListItem>,
    private val selectItem:(planetId: String)->Unit): RecyclerView.Adapter<PlanetsAdapter.ViewHolder>() {

        private var selectedItemPosition=0

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        return ViewHolder(
            ItemPlanetBinding.inflate(
                LayoutInflater
                    .from(parent.context)
            )
        )
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(planetList[position],position)
    }

    override fun getItemCount(): Int {
        return planetList.size
    }

    inner class ViewHolder(private val binding: ItemPlanetBinding): RecyclerView.ViewHolder(binding.root){
        @SuppressLint("UseCompatLoadingForDrawables", "NotifyDataSetChanged")
        fun bind(planetListItem: PlanetListItem, position: Int){

            Glide.with(binding.root).load(planetListItem.image).into(binding.image)
            binding.planetNameTv.text=planetListItem.name

            if (selectedItemPosition==position){
                binding.root.background=binding.root.context.getDrawable(R.drawable.button_bg_44)
                selectItem(planetListItem.planet_id)
            }else{
                binding.root.background=binding.root.context.getDrawable(R.drawable.blur_rec_28)
            }

            binding.root.setOnClickListener {
                selectedItemPosition=position
                notifyDataSetChanged()
            }

        }
    }

}