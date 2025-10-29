package com.example.cosmic.presentation.main.update_profile

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentUpdateProfileBinding
import com.example.cosmic.other.common.Constants
import com.example.cosmic.other.states.DataState
import com.example.cosmic.other.states.LoadingState
import com.example.cosmic.other.util.viewVisibility
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.snackbar.Snackbar
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class UpdateProfileFragment: Fragment() {

    private val viewModel by viewModels<UpdateProfileViewModel>()
    private lateinit var binding: FragmentUpdateProfileBinding
    private lateinit var pickImageLauncher: ActivityResultLauncher<String>
    private var imageUrl:String?=null
    private var imageUri:Uri?=null
    private lateinit var imageViewList: List<View>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         pickImageLauncher = registerForActivityResult(
            ActivityResultContracts.GetContent()
        ) { uri: Uri? ->
            uri?.let {
                imageUri=uri
                viewModel.uploadImage(it)
            }
        }
    }


    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentUpdateProfileBinding.inflate(layoutInflater)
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
                    binding.saveBtn.visibility= View.INVISIBLE
                    binding.buttonProgress.visibility= View.VISIBLE
                }
            }
        }
        viewModel.imageLoading.observe(viewLifecycleOwner){
            when(it) {
                LoadingState.Loading -> {
                    viewVisibility(imageViewList,0)
                }
            }
        }
        viewModel.updateProfileResponse.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    binding.saveBtn.visibility= View.VISIBLE
                    binding.buttonProgress.visibility= View.INVISIBLE
                    Snackbar.make(binding.root, it.e.message.toString(), Snackbar.LENGTH_SHORT)
                        .setAction("RETRY") {
                            viewModel.updateProfile(
                                binding.editPearsonName.text.toString(),
                                binding.editBio.text.toString(),
                                imageUrl?:return@setAction
                            )
                        }
                        .show()

                }
                DataState.Loading -> {}
                is DataState.Success<*> -> {
                    binding.saveBtn.visibility= View.VISIBLE
                    binding.buttonProgress.visibility= View.INVISIBLE
                    findNavController().popBackStack()
                }
            }
        }
        viewModel.imageUrl.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    viewVisibility(imageViewList,1)
                    Snackbar.make(binding.root, it.e.message.toString(), Snackbar.LENGTH_SHORT)
                        .setAction("RETRY") {
                            viewModel.uploadImage(imageUri?:return@setAction)
                        }
                        .show()
                }
                DataState.Loading -> {}
                is DataState.Success<String> -> {
                    imageUrl=it.data
                    Glide.with(requireContext()).load(imageUrl).into(binding.profileImage)
                    viewVisibility(imageViewList,1)
                }
            }
        }
    }

    private fun initUi() {



        imageViewList=listOf(
            binding.imageProgress,
            binding.addImage
        )


        viewVisibility(imageViewList,1)

        val appBar=requireActivity().findViewById<ConstraintLayout>(R.id.appBar)
        val bottomNav=requireActivity().findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.visibility= View.GONE
        appBar.visibility= View.GONE

        binding.editPearsonName.setText(arguments?.getString(Constants.FULL_NAME,""))
        binding.pearsonNameTv.setText(arguments?.getString(Constants.FULL_NAME,""))
        binding.bioTv.setText(arguments?.getString(Constants.BIO,""))
        binding.editBio.setText(arguments?.getString(Constants.BIO,""))
        imageUrl=arguments?.getString(Constants.IMAGE,"")
        Glide.with(requireContext()).load(imageUrl).into(binding.profileImage)

        binding.addImage.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }

        binding.saveBtn.setOnClickListener {
            viewModel.updateProfile(
                      binding.editPearsonName.text.toString(),
                      binding.bioTv.text.toString(),
                      imageUrl?:return@setOnClickListener
                  )

        }


    }

}