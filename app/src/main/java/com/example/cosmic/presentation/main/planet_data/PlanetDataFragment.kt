package com.example.cosmic.presentation.main.planet_data

import android.os.Bundle
import android.text.TextUtils.split
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.bumptech.glide.Glide
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentPlanetDataBinding
import com.example.cosmic.domain.model.get_planet.PlanetData
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.example.cosmic.other.util.viewVisibility
import com.google.android.material.bottomnavigation.BottomNavigationView
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class PlanetDataFragment: Fragment() {

    private lateinit var binding: FragmentPlanetDataBinding
    private var planetId: String=""
    private lateinit var viewList: List<View>
    private val viewModel by viewModels<PlanetDataViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentPlanetDataBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initUi()
        subscribeToLiveData()

    }

    private fun subscribeToLiveData() {
        viewModel.loading.observe(viewLifecycleOwner){
            when(it) {
                LoadingState.Loading -> {
                    viewVisibility(viewList,0)
                }
            }
        }
        viewModel.resultData.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    viewVisibility(viewList,2)
                    binding.error.errorTv.text=it.e.message.toString()
                }
                DataState.Loading -> {}
                is DataState.Success<PlanetData> -> {
                    viewVisibility(viewList,1)
                    binding.massTv.text=it.data.mass
                    binding.gravityTv.text=it.data.grav
                    binding.dayLengthTv.text=it.data.day_lenth
                    binding.velocityTv.text=it.data.velocity
                    binding.tempTv.text=it.data.temp
                    planetId=it.data.planets_id

                    viewModel.addPoints(it.data.planets_id,it.data.points)

                    viewModel.isFavorite(planetId).observe(viewLifecycleOwner){isFav->
                        binding.favoriteBtn.setImageResource(
                            if (isFav) R.drawable.ic_check_favorite
                            else R.drawable.ic_uncheck_favorite
                        )
                    }


                    var text=it.data.distance.split("[()]".toRegex())
                    binding.distanceUnityTv.text=getString(R.string.distance_from_nsun_106_km,text[1])
                    binding.distanceTv.text=text[0]
                    Glide.with(requireContext()).load(it.data.image).into(binding.planetImage)
                }
            }
        }






    }

    private fun initUi() {

        viewList=listOf(
            binding.progress.root,
            binding.view,
            binding.error.root
        )

        viewVisibility(viewList,false)

        val appBar=requireActivity().findViewById<ConstraintLayout>(R.id.appBar)
        val bottomNav=requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.visibility= View.GONE
        appBar.visibility= View.GONE
        val planetDataId=arguments?.getString(Constants.PLANETS_DATA_ID)
        val planetName=arguments?.getString(Constants.PLANET_NAME)
        binding.planetNameTv.text=planetName

        if (planetDataId!=null){
            viewModel.getPlanetData(planetDataId)
        }

        binding.favoriteBtn.setOnClickListener {
            if (planetId!=""){
                viewModel.toggleFavorite(planetId)
            }
        }

    }

}