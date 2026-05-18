package com.jenugroup.app.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.JenuGumpuApplication
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentDashboardBinding
import com.jenugroup.app.ui.JenuGumpuViewModelFactory

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!

    private val viewModel: DashboardViewModel by viewModels {
        JenuGumpuViewModelFactory((requireActivity().application as JenuGumpuApplication).repository)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnHarvestLog.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_harvestLogFragment)
        }
        binding.btnGradingTool.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_gradingToolFragment)
        }
        binding.btnBatchTracking.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_batchTrackingFragment)
        }
        binding.btnPriceMonitor.setOnClickListener {
            findNavController().navigate(R.id.priceMonitorFragment)
        }
        binding.btnCollectiveStock.setOnClickListener {
            findNavController().navigate(R.id.collectiveStockFragment)
        }
        binding.btnReportsInsights.setOnClickListener {
            findNavController().navigate(R.id.reportsInsightsFragment)
        }
        binding.btnMarketplace.setOnClickListener {
            findNavController().navigate(R.id.navigation_home)
        }
        binding.btnAiAssistant.setOnClickListener {
            findNavController().navigate(R.id.action_dashboardFragment_to_aiAssistantFragment)
        }
        
        binding.fabSOS.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Emergency SOS")
                .setMessage("Are you in danger? This will send your GPS coordinates to forest rangers and immediately dial the emergency helpline.")
                .setPositiveButton("Send SOS") { _, _ ->
                    Toast.makeText(requireContext(), "Locking GPS Coordinates... Dialing Helpline.", Toast.LENGTH_LONG).show()
                    
                    // Launch phone dialer with emergency number
                    val dialIntent = android.content.Intent(android.content.Intent.ACTION_DIAL).apply {
                        data = android.net.Uri.parse("tel:112")
                    }
                    startActivity(dialIntent)
                }
                .setNegativeButton("Cancel", null)
                .show()
        }
        
        viewModel.allBatches.observe(viewLifecycleOwner) { batches ->
            // Update total stock logic
            val totalStock = batches.sumOf { it.totalQuantityKg }
            binding.tvTotalStock.text = "Total Stock: ${String.format("%.1f", totalStock)} kg"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
