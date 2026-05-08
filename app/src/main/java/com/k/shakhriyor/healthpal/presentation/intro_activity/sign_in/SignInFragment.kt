package com.k.shakhriyor.healthpal.presentation.intro_activity.sign_in

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.k.shakhriyor.healthpal.R
import com.k.shakhriyor.healthpal.databinding.FragmentSignInBinding
import com.k.shakhriyor.healthpal.presentation.main_activity.MainActivity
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
        super.onCreateView(inflater, container, savedInstanceState)
        binding= FragmentSignInBinding.inflate(layoutInflater)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initUI()
        subscribeToLiveData()

    }

    private fun subscribeToLiveData() {
        viewModel.loading.observe(viewLifecycleOwner){
            binding.progress.isVisible=it
            binding.signInBtn.text=if (it) "" else "Kirish"
        }
        viewModel.events.observe(viewLifecycleOwner){
            when(it) {
                SignInViewModel.Event.ConnectionError -> {
                    Toast.makeText(requireContext(), "Ulanish xatosi", Toast.LENGTH_SHORT).show()
                }
                SignInViewModel.Event.Error -> {
                    Toast.makeText(requireContext(), "Qandaydir xatolik", Toast.LENGTH_SHORT).show()
                }

            }
        }
        viewModel.isLoggedIn.observe(viewLifecycleOwner){
            if (it){
                Intent(requireActivity(), MainActivity::class.java).apply {
                    startActivity(this)
                }
                requireActivity().finish()
            }
        }
    }

    private fun initUI() {
        binding.signInBtn.setOnClickListener {
            viewModel.signIn(binding.email.text.toString(),binding.password.text.toString())
        }
    }


}