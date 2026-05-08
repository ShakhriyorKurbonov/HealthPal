package com.k.shakhriyor.healthpal.presentation.intro_activity.onboarding

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.k.shakhriyor.healthpal.R
import com.k.shakhriyor.healthpal.databinding.ItemOnboardingBinding

class OnboardingAdapter: RecyclerView.Adapter<OnboardingAdapter.OnboardingViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnboardingViewHolder {
        return OnboardingViewHolder(ItemOnboardingBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(
        holder: OnboardingViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class OnboardingViewHolder(private val binding: ItemOnboardingBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(page: Triple<Int,Int, Int>){
            binding.pagerImg.setImageResource(page.first)
            binding.infoTitle.text=binding.root.context.getText(page.second)
            binding.infoDesc.text=binding.root.context.getText(page.third)
        }
    }

    companion object{
        val list=listOf(
            Triple(R.drawable.image_1,R.string.onboarding_title_1,R.string.onboarding_description_1),
            Triple(R.drawable.image,R.string.onboarding_title_2,R.string.onboarding_description_2),
            Triple(R.drawable.image_2,R.string.onboarding_title_3,R.string.onboarding_description_3)
        )
    }



}