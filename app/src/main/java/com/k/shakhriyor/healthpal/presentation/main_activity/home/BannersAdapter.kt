package com.k.shakhriyor.healthpal.presentation.main_activity.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.k.shakhriyor.healthpal.databinding.ItemBannerBinding
import com.k.shakhriyor.healthpal.domain.model.home.Banner

class BannersAdapter(val bannerList: List<Banner>): RecyclerView.Adapter<BannersAdapter.BannerViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): BannerViewHolder {
        return BannerViewHolder(ItemBannerBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(
        holder: BannerViewHolder,
        position: Int
    ) {
        holder.bind(bannerList[position])
    }

    override fun getItemCount(): Int {
        return bannerList.size
    }


    inner class BannerViewHolder(private val binding: ItemBannerBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(banner: Banner){
            Glide.with(binding.root.context).load(banner.image).into(binding.image)
            binding.title.text=banner.title
            binding.description.text=banner.description
        }
    }

}