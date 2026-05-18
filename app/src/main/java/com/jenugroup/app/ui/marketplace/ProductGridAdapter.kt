package com.jenugroup.app.ui.marketplace

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.jenugroup.app.R
import com.jenugroup.app.data.remote.Product
import com.jenugroup.app.databinding.ItemProductGridBinding

class ProductGridAdapter(
    private val products: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductGridAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductGridBinding) :
        RecyclerView.ViewHolder(binding.root) {
        
        fun bind(product: Product) {
            binding.tvProductName.text = product.name
            binding.tvProductPrice.text = "₹${product.pricePerKg.toInt()} / kg"
            binding.tvProductRating.text = "★ ${product.rating} (120 reviews)"

            val drawableRes = when (product.imageUrl) {
                "acacia" -> R.drawable.acacia_honey
                "coffee" -> R.drawable.coffee_blossom_honey
                "jamun" -> R.drawable.jamun_honey
                "tulsi" -> R.drawable.tulsi_honey
                "wildflower" -> R.drawable.wildflower_honey
                "eucalyptus" -> R.drawable.eucalyptus_honey
                "litchi" -> R.drawable.litchi_honey
                "mustard" -> R.drawable.mustard_honey
                else -> R.drawable.splash_logo
            }
            binding.ivProductImage.setImageResource(drawableRes)

            binding.root.setOnClickListener {
                onItemClick(product)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductGridBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(products[position])
    }

    override fun getItemCount() = products.size
}
