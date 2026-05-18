package com.jenugroup.app.ui.marketplace

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jenugroup.app.R

data class CartItem(
    val name: String,
    val price: Int,
    val imageUrl: String
)

class CartAdapter(
    private val cartItems: MutableList<CartItem>,
    private val onRemoveItem: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val ivCartItemImage: ImageView = view.findViewById(R.id.ivCartItemImage)
        val tvCartItemName: TextView = view.findViewById(R.id.tvCartItemName)
        val tvCartItemPrice: TextView = view.findViewById(R.id.tvCartItemPrice)
        val btnRemoveCartItem: ImageButton = view.findViewById(R.id.btnRemoveCartItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart_product, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = cartItems[position]
        holder.tvCartItemName.text = item.name
        holder.tvCartItemPrice.text = "₹${item.price}"

        val drawableRes = when (item.imageUrl) {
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
        holder.ivCartItemImage.setImageResource(drawableRes)

        holder.btnRemoveCartItem.setOnClickListener {
            onRemoveItem(item)
        }
    }

    override fun getItemCount() = cartItems.size
}
