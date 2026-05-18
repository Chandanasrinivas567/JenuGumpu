package com.jenugroup.app.ui.features

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.jenugroup.app.databinding.FragmentVerifyPurityBinding

class VerifyPurityFragment : Fragment() {
    private var _binding: FragmentVerifyPurityBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentVerifyPurityBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        binding.btnScanner.setOnClickListener {
            binding.progressBar.visibility = View.VISIBLE
            binding.btnScanner.isEnabled = false
            binding.btnScanner.text = "Scanning..."

            Handler(Looper.getMainLooper()).postDelayed({
                binding.layoutScanner.visibility = View.GONE
                binding.layoutResults.visibility = View.VISIBLE
            }, 2000)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
