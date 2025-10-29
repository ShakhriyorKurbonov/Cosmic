package com.example.cosmic.presentation.intro.sign_up

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.cosmic.databinding.FragmentSignUpBinding
import com.example.cosmic.other.states.AuthState
import com.example.cosmic.presentation.intro.sign_in.SignInViewModel
import com.example.cosmic.presentation.main.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue

@AndroidEntryPoint
class SignUpFragment: Fragment() {
    private lateinit var binding: FragmentSignUpBinding
    private val viewModel by viewModels<SignUpViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSignUpBinding.inflate(layoutInflater)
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
                is AuthState.Error -> {}
                AuthState.Idle -> {}
                AuthState.Loading -> {
                    binding.signUpBtn.visibility=View.INVISIBLE
                    binding.progress.visibility=View.VISIBLE
                }
                is AuthState.Success -> {}
                AuthState.UnLoading -> {}
            }
        }

        viewModel.resultState.observe(viewLifecycleOwner){
            when(it){
                is AuthState.Error -> {
                    Toast.makeText(requireContext(), "${it.exception?.message}", Toast.LENGTH_SHORT).show()
                    binding.signUpBtn.visibility=View.VISIBLE
                    binding.progress.visibility=View.INVISIBLE
                }
                AuthState.Idle -> {}
                AuthState.Loading -> {}
                is AuthState.Success -> {
                    binding.signUpBtn.visibility=View.VISIBLE
                    binding.progress.visibility=View.INVISIBLE
                    if (viewModel.getUser()!=null){
                        Intent(requireActivity(), MainActivity::class.java).apply {
                            startActivity(this)
                            requireActivity().finish()
                        }
                    }
                }
                AuthState.UnLoading -> {}
            }
        }
    }

    private fun initUi() {
        binding.signUpBtn.setOnClickListener {
            viewModel.signUpWithEmail(
                binding.fullNameEt.text.toString(),
                binding.emailEt.text.toString(),
                binding.passwordEt.text.toString()
            )
        }

        binding.signIn.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.google.setOnClickListener {
            viewModel.signInWithGoogle(requireContext())
        }
    }
}