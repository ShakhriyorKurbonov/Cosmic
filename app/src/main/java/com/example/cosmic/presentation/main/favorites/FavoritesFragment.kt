package com.example.cosmic.presentation.main.favorites

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.compose.ui.unit.Constraints
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentFavoriteBinding
import com.example.cosmic.domain.model.favorites.FavoriteId
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.example.cosmic.other.util.SpaceItemDecoration
import com.example.cosmic.other.util.toPx
import com.example.cosmic.other.util.viewVisibility
import com.google.android.material.bottomnavigation.BottomNavigationView
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FavoritesFragment: Fragment() {
    private lateinit var binding: FragmentFavoriteBinding
    private val viewModel by viewModels<FavoritesViewModel>()
    private lateinit var viewList: List<View>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentFavoriteBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initUi()
        subscribeToLiveData()

    }

    private fun subscribeToLiveData() {
        viewModel.favorites.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    viewVisibility(viewList,1)
                }
                DataState.Loading -> {}
                is DataState.Success<List<PlanetDetail>> -> {
                    viewVisibility(viewList,2)
                    binding.favoriteList.adapter= FavoritesAdapter(it.data,
                        ::onItemClick,
                        ::onItemClickLike)
                }
            }
        }
        viewModel.loading.observe(viewLifecycleOwner){
            when(it) {
                LoadingState.Loading -> {
                    viewVisibility(viewList,0)
                }
            }
        }
    }

    private fun initUi() {

        val appBar=requireActivity().findViewById<ConstraintLayout>(R.id.appBar)
        val bottomNav=requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
        val appBarText=requireActivity().findViewById<TextView>(R.id.appBarTxt)
        val profileBtn=requireActivity().findViewById<ImageView>(R.id.profile)
        profileBtn.setOnClickListener {
            findNavController().navigate(R.id.favoriteFragmentToProfileFragment)
        }
        appBarText.text=getString(R.string.favorite)
        bottomNav.visibility= View.VISIBLE
        appBar.visibility= View.VISIBLE

        viewList=listOf(
            binding.progress.root,
            binding.error.root,
            binding.viewContainer
        )

        binding.favoriteList.addItemDecoration(SpaceItemDecoration(0,26f.toPx(requireContext()),0,0))

        viewModel.loadFavorites()

        viewVisibility(viewList,false)

    }

  private fun  onItemClick(planet_data_id: String,planet_name: String){
      val bundle= Bundle().apply {
          putString(Constants.PLANETS_DATA_ID,planet_data_id)
          putString(Constants.PLANET_NAME,planet_name)
      }
      findNavController().navigate(R.id.favoriteFragmentToPlanetDataFragment,bundle)
  }
  private fun  onItemClickLike(planet_id: String){
      viewModel.deleteFavorite(planet_id)
  }


}