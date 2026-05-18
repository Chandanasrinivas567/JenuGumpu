package com.jenugroup.app.ui.batch

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.jenugroup.app.JenuGumpuApplication
import com.jenugroup.app.databinding.FragmentBatchTrackingBinding
import com.jenugroup.app.ui.JenuGumpuViewModelFactory

class BatchTrackingFragment : Fragment() {

    private var _binding: FragmentBatchTrackingBinding? = null
    private val binding get() = _binding!!

    private val viewModel: BatchTrackingViewModel by viewModels {
        JenuGumpuViewModelFactory((requireActivity().application as JenuGumpuApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBatchTrackingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnGenerateBatch.setOnClickListener {
            val quantityStr = binding.etBatchQuantity.text.toString()
            if (quantityStr.isNotBlank()) {
                val quantity = quantityStr.toDoubleOrNull() ?: 0.0
                viewModel.generateBatch(quantity)
                Toast.makeText(requireContext(), "Batch Generated", Toast.LENGTH_SHORT).show()
                binding.etBatchQuantity.text?.clear()
            } else {
                Toast.makeText(requireContext(), "Enter quantity", Toast.LENGTH_SHORT).show()
            }
        }
        
        viewModel.allBatches.observe(viewLifecycleOwner) { batches ->
            // In a real app we'd use a RecyclerView here. For simplicity, we just show count.
            binding.tvBatchesList.text = "Total Batches: ${batches.size}\n\n" +
                    batches.joinToString("\n\n") { 
                        "📦 ${it.id} - ${it.totalQuantityKg} kg (${it.status})\n   ⏳ Shelf-Life: 18 Months (Exp: Dec 2027)" 
                    }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
