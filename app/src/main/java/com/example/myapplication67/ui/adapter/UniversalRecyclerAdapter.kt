package com.example.myapplication67.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication67.BR
import com.example.myapplication67.ui.util.ClickHelper

class UniversalRecyclerAdapter<T>(
    private val layoutId: Int,
    private val itemList:List<T>,
    private val clickHelper: ClickHelper
): RecyclerView.Adapter<UniversalRecyclerAdapter<T>.MyViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): UniversalRecyclerAdapter<T>.MyViewHolder {
       val view: ViewDataBinding= DataBindingUtil.inflate(LayoutInflater.from(parent.context),layoutId,parent,false)
        return MyViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: UniversalRecyclerAdapter<T>.MyViewHolder,
        position: Int
    ) {
      holder.bind(itemList[position])
    }

    override fun getItemCount(): Int {
        return itemList.size
    }

    inner class MyViewHolder(private val binding: ViewDataBinding): RecyclerView.ViewHolder(binding.root){

        fun bind(item:T) {
            binding.setVariable(BR.data,item)
            binding.setVariable(BR.clickhelper,clickHelper)
            binding.executePendingBindings()

        }

    }


}