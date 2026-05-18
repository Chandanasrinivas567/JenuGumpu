package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.jenugroup.app.R
import com.jenugroup.app.data.MockData
import com.jenugroup.app.databinding.FragmentWishlistBinding

class WishlistFragment : Fragment() {
    private var _binding: FragmentWishlistBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWishlistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        loadWishlist()
    }
    
    private fun loadWishlist() {
        val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", android.content.Context.MODE_PRIVATE)
        val wishlistSet = prefs.getStringSet("wishlist_items", mutableSetOf()) ?: mutableSetOf()
        
        val wishlistedProducts = MockData.mockProducts.filter { wishlistSet.contains(it.name) }
        
        if (wishlistedProducts.isEmpty()) {
            binding.layoutEmptyState.visibility = View.VISIBLE
            binding.recyclerViewWishlist.visibility = View.GONE
        } else {
            binding.layoutEmptyState.visibility = View.GONE
            binding.recyclerViewWishlist.visibility = View.VISIBLE
            
            binding.recyclerViewWishlist.layoutManager = GridLayoutManager(requireContext(), 3)
            binding.recyclerViewWishlist.adapter = ProductGridAdapter(wishlistedProducts) { product ->
                val bundle = Bundle().apply {
                    putString("productName", product.name)
                    putDouble("productPrice", product.pricePerKg)
                    putString("productDescription", product.description)
                    putString("productImageUrl", product.imageUrl)
                }
                findNavController().navigate(R.id.productDetailFragment, bundle)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
