package com.jenugroup.app.ui.harvest

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.JenuGumpuApplication
import com.jenugroup.app.databinding.FragmentHarvestLogBinding
import com.jenugroup.app.ui.JenuGumpuViewModelFactory

class HarvestLogFragment : Fragment() {

    private var _binding: FragmentHarvestLogBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HarvestLogViewModel by viewModels {
        JenuGumpuViewModelFactory((requireActivity().application as JenuGumpuApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHarvestLogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSave.setOnClickListener {
            val source = binding.spinnerFloralSource.selectedItem?.toString() ?: ""
            val grade = binding.spinnerGrade.selectedItem?.toString() ?: ""
            val quantityStr = binding.etQuantity.text.toString()

            if (source.isNotBlank() && quantityStr.isNotBlank()) {
                val quantity = quantityStr.toDoubleOrNull() ?: 0.0
                viewModel.saveHarvest(System.currentTimeMillis(), source, grade, quantity)
                Toast.makeText(requireContext(), "Harvest Saved", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            } else {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
