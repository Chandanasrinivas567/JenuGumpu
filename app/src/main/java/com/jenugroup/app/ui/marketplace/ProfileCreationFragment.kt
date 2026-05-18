package com.jenugroup.app.ui.marketplace

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.databinding.FragmentProfileCreationBinding

class ProfileCreationFragment : Fragment() {
    private var _binding: FragmentProfileCreationBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileCreationBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadProfileData()

        binding.btnSaveProfile.setOnClickListener {
            saveProfileData()
        }
    }

    private fun loadProfileData() {
        val sharedPref = requireActivity().getSharedPreferences("JenuProfile", Context.MODE_PRIVATE)
        binding.etFullName.setText(sharedPref.getString("name", ""))
        binding.etEmail.setText(sharedPref.getString("email", ""))
        binding.etPhone.setText(sharedPref.getString("phone", ""))
        binding.etAddress.setText(sharedPref.getString("address", ""))
        
        val role = sharedPref.getString("role", "buyer")
        if (role == "producer") {
            binding.rbProducer.isChecked = true
        } else {
            binding.rbBuyer.isChecked = true
        }
    }

    private fun saveProfileData() {
        val name = binding.etFullName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()
        val address = binding.etAddress.text.toString().trim()
        val role = if (binding.rbProducer.isChecked) "producer" else "buyer"

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(context, "Name and Email are required", Toast.LENGTH_SHORT).show()
            return
        }

        val sharedPref = requireActivity().getSharedPreferences("JenuProfile", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            putString("name", name)
            putString("email", email)
            putString("phone", phone)
            putString("address", address)
            putString("role", role)
            apply()
        }

        Toast.makeText(context, "Profile Saved Successfully!", Toast.LENGTH_SHORT).show()
        findNavController().navigateUp()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
