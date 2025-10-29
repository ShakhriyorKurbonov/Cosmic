package com.example.cosmic.presentation.intro.sign_in

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.cosmic.R
import com.example.cosmic.databinding.FragmentSignInBinding
import com.example.cosmic.domain.model.User
import com.example.cosmic.other.states.AuthState
import com.example.cosmic.other.states.DataState
import com.example.cosmic.presentation.main.MainActivity
import com.google.android.material.snackbar.Snackbar
import com.google.firebase.firestore.FirebaseFirestore
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SignInFragment: Fragment() {

    private lateinit var binding: FragmentSignInBinding
    private val viewModel by viewModels<SignInViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentSignInBinding.inflate(layoutInflater)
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
                    binding.signInBtn.visibility=View.INVISIBLE
                    binding.progress.visibility=View.VISIBLE
                }
                is AuthState.Success -> {}
                AuthState.UnLoading -> {}
            }
        }

        viewModel.resetPasswordResult.observe(viewLifecycleOwner){
            when(it) {
                is DataState.Error<*> -> {
                    Snackbar.make(binding.root,it.e.message.toString(), Snackbar.LENGTH_SHORT).show()
                }
                DataState.Loading -> {}
                is DataState.Success<Nothing?> -> {
                    Snackbar.make(binding.root,"Send link to email for forgot password", Snackbar.LENGTH_SHORT).show()
                }
            }
        }

        viewModel.resultState.observe(viewLifecycleOwner){
            when(it){
                is AuthState.Error -> {
                    Toast.makeText(requireContext(), "${it.exception?.message}", Toast.LENGTH_SHORT).show()
                    binding.signInBtn.visibility=View.VISIBLE
                    binding.progress.visibility=View.INVISIBLE
                }
                AuthState.Idle -> {}
                AuthState.Loading -> {}
                is AuthState.Success -> {
                    binding.signInBtn.visibility=View.VISIBLE
                    binding.progress.visibility=View.INVISIBLE
                    if (viewModel.getCurrentUser()!=null){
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
        binding.signInBtn.setOnClickListener {
           viewModel.signInWithEmail(
               binding.emailEt.text.toString(),
               binding.passwordEt.text.toString()
           )
        }

        binding.resetPassword.setOnClickListener {
            viewModel.resetPassword(binding.emailEt.text.toString())
        }

        binding.signUp.setOnClickListener {
            findNavController().navigate(R.id.signInFragmentToSignUpFragment)
        }
        binding.google.setOnClickListener {
            viewModel.signInWithGoogle(requireContext())
        }
    }

}