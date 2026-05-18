package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentProductDetailBinding

class ProductDetailFragment : Fragment() {
    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var speechRecognizerLauncher: androidx.activity.result.ActivityResultLauncher<android.content.Intent>
    private var currentProductName = ""
    private var currentProductDesc = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        speechRecognizerLauncher = registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == android.app.Activity.RESULT_OK) {
                val data = result.data
                val results = data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)
                val spokenText = results?.get(0)?.lowercase() ?: ""
                
                if (spokenText.contains("add") || spokenText.contains("cart")) {
                    binding.btnAddToCart.performClick()
                } else if (spokenText.contains("buy") || spokenText.contains("now")) {
                    binding.btnBuyNow.performClick()
                } else {
                    android.widget.Toast.makeText(requireContext(), "Command not recognized. Say 'Add to cart' or 'Buy now'", android.widget.Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        currentProductName = arguments?.getString("productName") ?: "Acacia Honey"
        val productPrice = arguments?.getDouble("productPrice") ?: 450.0
        currentProductDesc = arguments?.getString("productDescription") ?: "Detailed Description"
        val productImageUrl = arguments?.getString("productImageUrl") ?: "acacia"

        binding.tvDetailName.text = currentProductName
        binding.tvDetailPrice.text = "₹${productPrice.toInt()} / kg"
        binding.tvDetailDescription.text = currentProductDesc

        val drawableRes = when (productImageUrl) {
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
        binding.ivDetailImage.setImageResource(drawableRes)
        
        binding.btnAddToCart.setOnClickListener {
            val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", android.content.Context.MODE_PRIVATE)
            val cartSet = prefs.getStringSet("cart_items", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
            // Format: "ProductName|Price|ImageUrl"
            cartSet.add("$currentProductName|${productPrice.toInt()}|$productImageUrl")
            prefs.edit().putStringSet("cart_items", cartSet).apply()

            android.widget.Toast.makeText(requireContext(), "$currentProductName added to Cart", android.widget.Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }

        binding.btnAddToWishlist.setOnClickListener {
            val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", android.content.Context.MODE_PRIVATE)
            val wishlistSet = prefs.getStringSet("wishlist_items", mutableSetOf())?.toMutableSet() ?: mutableSetOf()
            
            if (wishlistSet.contains(currentProductName)) {
                android.widget.Toast.makeText(requireContext(), "$currentProductName is already in your Wishlist!", android.widget.Toast.LENGTH_SHORT).show()
            } else {
                wishlistSet.add(currentProductName)
                prefs.edit().putStringSet("wishlist_items", wishlistSet).apply()
                android.widget.Toast.makeText(requireContext(), "$currentProductName added to Wishlist!", android.widget.Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBuyNow.setOnClickListener {
            val bundle = Bundle().apply {
                putDouble("productPrice", productPrice)
            }
            findNavController().navigate(R.id.action_productDetailFragment_to_checkoutFragment, bundle)
        }

        binding.fabVoice.setOnClickListener {
            val intent = android.content.Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(android.speech.RecognizerIntent.EXTRA_PROMPT, "Say 'Add to cart' or 'Buy now'")
            }
            try {
                speechRecognizerLauncher.launch(intent)
            } catch (e: Exception) {
                android.widget.Toast.makeText(requireContext(), "Voice input not supported", android.widget.Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
