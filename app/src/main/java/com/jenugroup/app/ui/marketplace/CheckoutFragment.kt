package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentCheckoutBinding

class CheckoutFragment : Fragment() {
    private var _binding: FragmentCheckoutBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCheckoutBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val productPrice = arguments?.getDouble("productPrice") ?: 1150.0
        val shipping = 50.0
        val total = productPrice + shipping

        binding.tvSubtotal.text = "₹${productPrice.toInt()}"
        binding.tvShipping.text = "₹${shipping.toInt()}"
        binding.tvTotal.text = "₹${total.toInt()}"

        binding.btnProceedPayment.setOnClickListener {
            val address = binding.etAddress.text.toString().trim()
            if (address.isEmpty()) {
                binding.etAddress.error = "Delivery address is required"
                return@setOnClickListener
            }
            val bundle = Bundle().apply {
                putDouble("totalPrice", total)
            }
            findNavController().navigate(R.id.action_checkoutFragment_to_paymentGatewayFragment, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
