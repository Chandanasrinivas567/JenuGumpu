package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentPaymentBinding

class PaymentGatewayFragment : Fragment() {
    private var _binding: FragmentPaymentBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPaymentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val totalPrice = arguments?.getDouble("totalPrice") ?: 1200.0
        binding.btnPayNow.text = "Pay ₹${totalPrice.toInt()} Securely"

        binding.rgPaymentOptions.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbCard -> binding.layoutCardDetails.visibility = View.VISIBLE
                else -> binding.layoutCardDetails.visibility = View.GONE
            }
        }
        
        // Default selection
        binding.rgPaymentOptions.check(R.id.rbUpi)

        binding.btnPayNow.setOnClickListener {
            val checkedId = binding.rgPaymentOptions.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(requireContext(), "Please select a payment method", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkedId == R.id.rbCard) {
                val cardNumber = binding.etCardNumber.text.toString().trim()
                if (cardNumber.length < 16) {
                    binding.etCardNumber.error = "Enter a valid 16-digit card number"
                    return@setOnClickListener
                }
            }

            // Simulate processing
            binding.progressBar.visibility = View.VISIBLE
            binding.btnPayNow.isEnabled = false
            binding.btnPayNow.text = "Processing..."

            Handler(Looper.getMainLooper()).postDelayed({
                Toast.makeText(requireContext(), "Payment Successful! Order Placed.", Toast.LENGTH_LONG).show()
                // Navigate to Orders and clear backstack of checkout flow
                findNavController().navigate(R.id.action_paymentGatewayFragment_to_navigation_orders)
            }, 2500)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
