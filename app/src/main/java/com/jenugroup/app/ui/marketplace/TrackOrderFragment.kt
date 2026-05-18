package com.jenugroup.app.ui.marketplace

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.jenugroup.app.databinding.FragmentTrackOrderBinding

class TrackOrderFragment : Fragment() {
    private var _binding: FragmentTrackOrderBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTrackOrderBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLiveLocation.setOnClickListener {
            // Mock delivery driver location: 12.9716° N, 77.5946° E (Bangalore)
            val gmmIntentUri = Uri.parse("geo:12.9716,77.5946?q=12.9716,77.5946(Delivery+Driver+Location)")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            
            if (mapIntent.resolveActivity(requireActivity().packageManager) != null) {
                startActivity(mapIntent)
            } else {
                // Fallback if Google Maps is not installed
                val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/?q=12.9716,77.5946"))
                if (browserIntent.resolveActivity(requireActivity().packageManager) != null) {
                    startActivity(browserIntent)
                } else {
                    Toast.makeText(requireContext(), "No application found to open maps.", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
