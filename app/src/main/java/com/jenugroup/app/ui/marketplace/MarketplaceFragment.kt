package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.jenugroup.app.R
import com.jenugroup.app.data.remote.Product
import com.jenugroup.app.databinding.FragmentMarketplaceBinding

class MarketplaceFragment : Fragment() {
    private var _binding: FragmentMarketplaceBinding? = null
    private val binding get() = _binding!!

    private lateinit var speechRecognizerLauncher: androidx.activity.result.ActivityResultLauncher<android.content.Intent>
    private lateinit var lensSearchLauncher: androidx.activity.result.ActivityResultLauncher<android.content.Intent>
    private lateinit var gridAdapter: ProductGridAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        speechRecognizerLauncher = registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == android.app.Activity.RESULT_OK) {
                val data = result.data
                val results = data?.getStringArrayListExtra(android.speech.RecognizerIntent.EXTRA_RESULTS)
                val spokenText = results?.get(0)?.trim() ?: ""
                
                val mockProducts = com.jenugroup.app.data.MockData.mockProducts
                val match = mockProducts.firstOrNull { it.name.contains(spokenText, ignoreCase = true) }
                
                if (match != null) {
                    val bundle = Bundle().apply {
                        putString("productName", match.name)
                        putDouble("productPrice", match.pricePerKg)
                        putString("productDescription", match.description)
                        putString("productImageUrl", match.imageUrl)
                    }
                    findNavController().navigate(R.id.productDetailFragment, bundle)
                } else {
                    binding.etSearch.setText(spokenText)
                }
            }
        }

        lensSearchLauncher = registerForActivityResult(androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == android.app.Activity.RESULT_OK) {
                android.widget.Toast.makeText(requireContext(), "Lens: Analyzing image...", android.widget.Toast.LENGTH_SHORT).show()
                
                // Simulate Lens identifying "Wildflower Honey"
                val mockProducts = com.jenugroup.app.data.MockData.mockProducts
                val match = mockProducts.firstOrNull { it.name.contains("Wildflower", ignoreCase = true) }
                
                if (match != null) {
                    binding.etSearch.setText(match.name)
                    val bundle = Bundle().apply {
                        putString("productName", match.name)
                        putDouble("productPrice", match.pricePerKg)
                        putString("productDescription", match.description)
                        putString("productImageUrl", match.imageUrl)
                    }
                    // Add a slight delay to simulate processing
                    view?.postDelayed({
                        findNavController().navigate(R.id.productDetailFragment, bundle)
                    }, 1000)
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMarketplaceBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val mockProducts = com.jenugroup.app.data.MockData.mockProducts

        binding.recyclerViewProducts.layoutManager = GridLayoutManager(requireContext(), 2)
        gridAdapter = ProductGridAdapter(mockProducts) { product ->
            val bundle = Bundle().apply {
                putString("productName", product.name)
                putDouble("productPrice", product.pricePerKg)
                putString("productDescription", product.description)
                putString("productImageUrl", product.imageUrl)
            }
            findNavController().navigate(R.id.productDetailFragment, bundle)
        }
        binding.recyclerViewProducts.adapter = gridAdapter
        
        // Setup Search Filter
        binding.etSearch.addTextChangedListener(object : android.text.TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: android.text.Editable?) {
                val query = s.toString().trim()
                val filteredList = if (query.isEmpty()) {
                    mockProducts
                } else {
                    mockProducts.filter { it.name.contains(query, ignoreCase = true) }
                }
                binding.recyclerViewProducts.adapter = ProductGridAdapter(filteredList) { product ->
                    val bundle = Bundle().apply {
                        putString("productName", product.name)
                        putDouble("productPrice", product.pricePerKg)
                        putString("productDescription", product.description)
                        putString("productImageUrl", product.imageUrl)
                    }
                    findNavController().navigate(R.id.productDetailFragment, bundle)
                }
            }
        })

        // Setup Voice Search
        binding.btnVoiceSearch.setOnClickListener {
            val intent = android.content.Intent(android.speech.RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(android.speech.RecognizerIntent.EXTRA_LANGUAGE_MODEL, android.speech.RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(android.speech.RecognizerIntent.EXTRA_PROMPT, "Speak a honey type...")
            }
            try {
                speechRecognizerLauncher.launch(intent)
            } catch (e: Exception) {
                android.widget.Toast.makeText(requireContext(), "Your device doesn't support Speech Recognition", android.widget.Toast.LENGTH_SHORT).show()
            }
        }

        // Setup Lens Search
        binding.btnLensSearch.setOnClickListener {
            val intent = android.content.Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE)
            try {
                lensSearchLauncher.launch(intent)
            } catch (e: Exception) {
                android.widget.Toast.makeText(requireContext(), "Camera not available", android.widget.Toast.LENGTH_SHORT).show()
            }
        }

        // Bind Unique Feature Cards
        binding.cardAdoptHive.setOnClickListener {
            findNavController().navigate(R.id.adoptHiveFragment)
        }
        binding.cardTraceOrigin.setOnClickListener {
            findNavController().navigate(R.id.traceOriginFragment)
        }
        binding.cardVerifyPurity.setOnClickListener {
            findNavController().navigate(R.id.verifyPurityFragment)
        }
        
        // Notifications button
        binding.btnNotifications.setOnClickListener {
            findNavController().navigate(R.id.navigation_notifications)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
