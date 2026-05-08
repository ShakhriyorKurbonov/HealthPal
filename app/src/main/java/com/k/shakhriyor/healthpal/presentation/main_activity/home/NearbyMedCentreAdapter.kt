package com.k.shakhriyor.healthpal.presentation.main_activity.home

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.datastore.preferences.core.preferencesOf
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.k.shakhriyor.healthpal.databinding.ItemMedicalCenBinding
import com.k.shakhriyor.healthpal.domain.model.home.NearbyMedicalCenter

class NearbyMedCentreAdapter(val list: List<NearbyMedicalCenter>): RecyclerView.Adapter<NearbyMedCentreAdapter.NearbyMedCentreViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NearbyMedCentreViewHolder {
        return NearbyMedCentreViewHolder(ItemMedicalCenBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(
        holder: NearbyMedCentreViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class NearbyMedCentreViewHolder(private val binding: ItemMedicalCenBinding): RecyclerView.ViewHolder(binding.root){
        fun bind(data: NearbyMedicalCenter){
            Glide.with(binding.root.context).load(data.image).into(binding.image)
            binding.title.text=data.name
        }
    }

}