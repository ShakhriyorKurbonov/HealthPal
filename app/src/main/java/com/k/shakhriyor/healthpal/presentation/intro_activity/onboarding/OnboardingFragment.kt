package com.k.shakhriyor.healthpal.presentation.intro_activity.onboarding

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.viewpager2.widget.ViewPager2
import com.k.shakhriyor.healthpal.R
import com.k.shakhriyor.healthpal.databinding.FragmentOnboardingBinding
import dagger.hilt.android.AndroidEntryPoint


class OnboardingFragment: Fragment() {


    private lateinit var binding: FragmentOnboardingBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        super.onCreateView(inflater, container, savedInstanceState)
        binding= FragmentOnboardingBinding.inflate(layoutInflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val dotsIndicator=binding.indicator
        val viewPager=binding.introPager
        val adaper= OnboardingAdapter()
        binding.introPager.adapter= adaper

        dotsIndicator.attachTo(viewPager)

        binding.nextBtn.setOnClickListener {
            if (viewPager.currentItem==adaper.itemCount-1){
                findNavController().navigate(R.id.action_onboardingFragment_to_signInFragment)
            }else{
                viewPager.currentItem+=1
            }
        }

    }

}