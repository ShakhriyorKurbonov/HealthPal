package com.k.shakhriyor.healthpal.presentation.main_activity.home

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.k.shakhriyor.healthpal.databinding.FragmentHomeBinding
import com.k.shakhriyor.healthpal.presentation.intro_activity.sign_in.SignInViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlin.math.abs

@AndroidEntryPoint
class HomeFragment: Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private val viewModel by viewModels<HomeViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         super.onCreateView(inflater, container, savedInstanceState)
        binding= FragmentHomeBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        initUi()
        subscribeToLiveData()

    }

    private fun subscribeToLiveData() {
        viewModel.liveData.observe(viewLifecycleOwner){

            Log.d("QAZ", "subscribeToLiveData: $it")
            binding.categoriesList.adapter= CategoryAdapter(it.categories)

            val viewPager=binding.banners

            viewPager.adapter= BannersAdapter(it.banners)

            val dotsIndicator=binding.indicator


            dotsIndicator.attachTo(viewPager)


            binding.medicalCentre.adapter= NearbyMedCentreAdapter(it.nearbyMedicalCenters)

        }
        viewModel.loading.observe(viewLifecycleOwner){
            binding.loading.progress.isVisible=it
        }
        viewModel.error.observe(viewLifecycleOwner){
            binding.error.root.isVisible=it
        }
        viewModel.viewVisibility.observe(viewLifecycleOwner){
            Log.d("QAZ", "subscribeToLiveData: $it")
            Toast.makeText(requireActivity(), "$it", Toast.LENGTH_SHORT).show()
            binding.homeView.isVisible=it
        }
        viewModel.events.observe(viewLifecycleOwner){
            when(it) {
                SignInViewModel.Event.ConnectionError ->{
                    binding.error.errorTxt.text="Ulanish Xatosi"
                }
                SignInViewModel.Event.Error -> {
                    binding.error.errorTxt.text="Qandaydir xatolik"
                }
            }
        }
    }

    private fun initUi() {


        binding.categoriesList.layoutManager= GridLayoutManager(requireActivity(),4)
        viewModel.getHome()


        binding.banners.offscreenPageLimit = 3
        binding.banners.clipToPadding = false
        binding.banners.clipChildren = false

        binding.banners.setPageTransformer { page, position ->
            page.translationX = -position * 50 // kartochkalar biroz ustma-ust
            page.scaleY = 1 - (0.3f * abs(position)) // kichikroq bo'ladi
            page.scaleX = 1 - (0.3f * abs(position)) // kichikroq bo'ladi
            page.alpha = 0.25f + (1 - abs(position)) // biroz fade effekti

        }

        binding.error.retryBtn.setOnClickListener {
            viewModel.getHome()
        }



    }


}