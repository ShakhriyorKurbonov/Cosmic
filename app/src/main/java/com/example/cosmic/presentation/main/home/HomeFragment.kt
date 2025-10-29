package com.example.cosmic.presentation.main.home

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.get
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentHomeBinding
import com.example.cosmic.domain.model.User
import com.example.cosmic.domain.model.get_planet.PlanetDetail
import com.example.cosmic.domain.model.get_planet.PlanetListItem
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.example.cosmic.other.util.SpaceItemDecoration
import com.example.cosmic.other.util.toPx
import com.example.cosmic.other.util.viewVisibility
import com.example.cosmic.presentation.SplashScreenActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment(): Fragment() {
    private lateinit var binding: FragmentHomeBinding
    private val viewModel by viewModels<HomeViewModel>()
    private var planetId=""
    private var planetDataId=""
    private var planetName=""
    private lateinit var planetViewList: List<View>
    private lateinit var viewList: List<View>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentHomeBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        viewModel.getUser()
        initUi()
        subscribeToLiveData()

    }

    private fun subscribeToLiveData() {
        viewModel.loading.observe(viewLifecycleOwner){
            when(it){
                LoadingState.Loading -> {
                    viewVisibility(viewList,0)
                }
            }
        }
        viewModel.result.observe(viewLifecycleOwner){
            when(it){
                is DataState.Error<*> -> {

                    viewVisibility(viewList,1)
                    Log.d("QAZ", "subscribeToLiveData: ${it.e.message.toString()}")
                    binding.error.errorTv.text=it.e.message.toString()
                }
                DataState.Loading -> {}
                is DataState.Success<List<PlanetListItem>> -> {
                    binding.planetList.adapter= PlanetsAdapter(it.data){ planetId ->
                        this.planetId=planetId
                        viewModel.getPlanetDetail(planetId)
                    }

                    viewVisibility(viewList,2,3)
                }
            }
        }

        viewModel.detailLoading.observe(viewLifecycleOwner){
            when(it) {
                LoadingState.Loading -> {
                    viewVisibility(planetViewList,0)
                }
            }
        }

        viewModel.detailResult.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                   viewVisibility(planetViewList,1)
                    binding.planetDetailError.errorTv.text=it.e.message.toString()
                }
                DataState.Loading -> {}
                is DataState.Success<PlanetDetail> -> {

                    viewModel.addPoints(it.data.planet_data_id,it.data.points)

                    planetDataId=it.data.planet_data_id
                    planetName=it.data.name
                   viewVisibility(planetViewList,2)
                    binding.titleTv.text=it.data.title
                    binding.planetNameTv.text=it.data.name
                    Glide.with(requireContext()).load(it.data.image).into(binding.image)
                    binding.descriptionTv.text=it.data.description
                }
            }
        }

        viewModel.userResult.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    if (it.e.message=="Data is null"||it.e.message=="User is null"){
                        viewModel.signOut()
                        requireActivity().finish()
                        Intent(requireContext(), SplashScreenActivity::class.java).apply{
                            startActivity(this)
                            requireActivity().finish()
                        }
                    }
                }
                DataState.Loading -> {}
                is DataState.Success<User> -> {
                    val nav=requireActivity().findViewById<NavigationView>(R.id.navigationView)
                    val headerView=nav.getHeaderView(0)
                    val name=headerView.findViewById<TextView>(R.id.pearsonNameTv)
                    val image=headerView.findViewById<ImageView>(R.id.profileImage)

                    name.text=it.data.full_name
                    if (it.data.image!=""){
                        Glide.with(requireContext()).load(it.data.image).into(image)
                    }
                }
            }
        }

    }

    private fun initUi() {

        binding.planetList.addItemDecoration(SpaceItemDecoration(0,0,0,12F.toPx(requireContext())))

        val appBar=requireActivity().findViewById<ConstraintLayout>(R.id.appBar)
        val bottomNav=requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
        val appBarText=requireActivity().findViewById<TextView>(R.id.appBarTxt)
        val profileBtn=requireActivity().findViewById<ImageView>(R.id.profile)
        profileBtn.setOnClickListener {
            findNavController().navigate(R.id.homeFragmentToProfileFragment)
        }
        appBarText.text=getString(R.string.fragment_home_solar_system)
        bottomNav.visibility= View.VISIBLE
        appBar.visibility= View.VISIBLE

        planetViewList=listOf(
            binding.planetDetailProgress.root,
            binding.planetDetailError.root,
            binding.planetDetailContainer
        )
        viewList=listOf(
            binding.progress.root,
            binding.error.root,
            binding.view,
            binding.planetDetailProgressContainer
        )

        viewVisibility(viewList,false)
        viewVisibility(planetViewList,false)

        binding.error.errorBtn.setOnClickListener {
            viewModel.getPlanetListItem()
        }

        binding.planetDetailError.errorBtn.setOnClickListener {
            if (planetId!=""){
                viewModel.getPlanetDetail(planetId)
            }
        }
        binding.toDetailsContainer.setOnClickListener {
            if (planetDataId!=""&&planetName!=""){
                val bundle= Bundle().apply {
                    putString(Constants.PLANETS_DATA_ID,planetDataId)
                    putString(Constants.PLANET_NAME,planetName)
                }
                findNavController().navigate(R.id.homeFragmentToPlanetDataFragment,bundle)
            }
        }


    }




}