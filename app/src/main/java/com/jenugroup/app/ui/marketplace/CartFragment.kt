package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentCartBinding

class CartFragment : Fragment() {
    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    private lateinit var cartAdapter: CartAdapter
    private var cartItems = mutableListOf<CartItem>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadCartItems()
        
        cartAdapter = CartAdapter(cartItems) { itemToRemove ->
            cartItems.remove(itemToRemove)
            cartAdapter.notifyDataSetChanged()
            saveCartItems()
            updateTotalAmount()
        }
        binding.recyclerViewCart.adapter = cartAdapter
        
        updateTotalAmount()
        
        binding.btnCheckout.setOnClickListener {
            findNavController().navigate(R.id.checkoutFragment)
        }
    }
    
    private fun loadCartItems() {
        val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", android.content.Context.MODE_PRIVATE)
        val cartSet = prefs.getStringSet("cart_items", mutableSetOf()) ?: mutableSetOf()
        
        cartItems.clear()
        for (itemString in cartSet) {
            val parts = itemString.split("|")
            if (parts.size >= 3) {
                cartItems.add(CartItem(parts[0], parts[1].toIntOrNull() ?: 0, parts[2]))
            }
        }
    }
    
    private fun saveCartItems() {
        val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", android.content.Context.MODE_PRIVATE)
        val cartSet = cartItems.map { "${it.name}|${it.price}|${it.imageUrl}" }.toSet()
        prefs.edit().putStringSet("cart_items", cartSet).apply()
    }
    
    private fun updateTotalAmount() {
        val amount = cartItems.sumOf { it.price }
        binding.tvTotalAmount.text = "₹$amount"
        binding.btnCheckout.isEnabled = amount > 0
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
