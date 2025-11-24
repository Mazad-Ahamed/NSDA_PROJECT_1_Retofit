package com.example.nsda_project_1

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.annotation.LayoutRes
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.nsda_project_1.databinding.ItemListBinding

class ProductAdapter(private val mylist : List<productmodel> ): RecyclerView.Adapter<ProductAdapter.ViewHolder>() {
    class ViewHolder(var binding : ItemListBinding): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductAdapter.ViewHolder {
        val binding = ItemListBinding.inflate(LayoutInflater.from(parent.context),parent,false)
   return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductAdapter.ViewHolder, position: Int) {
  val product = mylist[position]
        holder.binding.Title.text=product.title
        holder.binding.Prize.text="${product.price}"
        Glide.with(holder.itemView.context)
            .load(product.images)
            .into(holder.binding.circleImageView)
    }


    override fun getItemCount(): Int {
        return mylist.size
    }
}