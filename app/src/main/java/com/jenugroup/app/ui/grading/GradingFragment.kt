package com.jenugroup.app.ui.grading

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.jenugroup.app.databinding.FragmentGradingBinding

class GradingFragment : Fragment() {

    private var _binding: FragmentGradingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentGradingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // This is a static informative view for the prototype
        // Explaining grading criteria for honey hunters
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
