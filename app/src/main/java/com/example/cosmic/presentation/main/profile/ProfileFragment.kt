package com.example.cosmic.presentation.main.profile

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentProfileBinding
import com.example.cosmic.domain.model.User
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.example.cosmic.other.util.viewVisibility
import com.google.android.material.bottomnavigation.BottomNavigationView
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment: Fragment() {
    private lateinit var binding: FragmentProfileBinding
    private val viewModel by viewModels<ProfileViewModel>()
    private lateinit var viewList: List<View>
    private lateinit var progressViewList: List<View>
    private var full_name=""
    private var bio=""
    private var image=""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentProfileBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initUi()
        subscribeToLiveData()
    }

    private fun subscribeToLiveData() {
        viewModel.user.observe(viewLifecycleOwner){
            when(it){
                is DataState.Error<*> -> {
                    binding.error.errorTv.text=it.e.message.toString()
                    viewVisibility(viewList,1)
                }
                DataState.Loading -> {}
                is DataState.Success<User> -> {
                    full_name=it.data.full_name
                    bio=it.data.bio
                    binding.profileNameTv.text= full_name
                    binding.bioTv.text=bio
                    image=it.data.image
                    Glide.with(requireContext()).load(image).into(binding.profileImage)

                    binding.progressSwitch.isChecked=it.data.show_progress
                    if (it.data.show_progress){
                        viewModel.getPoints()
                        viewVisibility(listOf(binding.progressContainer),true)
                    }else{
                        viewVisibility(listOf(binding.progressContainer),false)
                    }
                    viewVisibility(viewList,0)
                }
            }
        }
        viewModel.loading.observe(viewLifecycleOwner){
            viewVisibility(viewList,2)
        }
        viewModel.pointsLoading.observe(viewLifecycleOwner){
            when(it) {
                LoadingState.Loading -> {
                    viewVisibility(progressViewList,2)
                }
            }
        }
        viewModel.points.observe(viewLifecycleOwner){
            when(it){
                is DataState.Error<*> -> {
                    viewVisibility(progressViewList,1)
                    binding.pointsError.errorTv.text=it.e.message.toString()
                }
                DataState.Loading -> {}
                is DataState.Success<List<Int>> -> {
                    val percent=(it.data[1]*100.0)/it.data[0]
                    binding.pointsProgress.setProgress(percent.toFloat())
                    binding.pointsTv.text=getString(R.string.percent,percent)
                    if (binding.progressSwitch.isChecked){
                        viewVisibility(progressViewList,0)
                        viewVisibility(listOf(binding.progressContainer),true)
                    }else{
                        viewVisibility(listOf(binding.progressContainer),false)
                    }
                }
            }

        }
        viewModel.isShowingProgress.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    viewModel.getProfile()
                }
                DataState.Loading -> {}
                is DataState.Success<Nothing?> ->{
                    viewModel.getProfile()
                }
            }
        }
    }

    private fun initUi() {


        val appBar=requireActivity().findViewById<ConstraintLayout>(R.id.appBar)
        val bottomNav=requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.visibility= View.GONE
        appBar.visibility= View.GONE



        binding.error.errorBtn.setOnClickListener {
            viewModel.getProfile()
        }
        binding.pointsError.errorBtn.setOnClickListener {
            viewModel.getPoints()
        }

        binding.progressSwitch.setOnCheckedChangeListener { buttonView, isChecked ->
            Toast.makeText(requireContext(), "$isChecked", Toast.LENGTH_SHORT).show()
            viewModel.setShowProgress(isChecked)
        }

        viewList=listOf(
            binding.viewContainer,
            binding.error.root,
            binding.progress.root
        )
        progressViewList=listOf(
            binding.pointsView,
            binding.pointsError.root,
            binding.pointsDataProgress.root
        )

        binding.editProfile.setOnClickListener{
            val bundle= Bundle().apply {
                putString(Constants.FULL_NAME,full_name)
                putString(Constants.BIO,bio)
                putString(Constants.IMAGE,image)
            }
            findNavController().navigate(R.id.profileFragmentToUpdateProfileFragment,bundle)
        }


    }

    override fun onStart() {
        super.onStart()
        viewModel.getProfile()
    }


}