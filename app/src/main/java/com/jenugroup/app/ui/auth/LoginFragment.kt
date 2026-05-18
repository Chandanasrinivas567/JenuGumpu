package com.jenugroup.app.ui.auth

import android.content.Context
import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentLoginBinding

class LoginFragment : Fragment() {
    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs = requireActivity().getSharedPreferences("JenuGumpuAuth", Context.MODE_PRIVATE)
        val storedEmail = prefs.getString("EMAIL", null)
        val storedPassword = prefs.getString("PASSWORD", null)

        if (storedEmail != null && storedPassword != null) {
            binding.etEmail.setText(storedEmail)
            binding.etPassword.setText(storedPassword)
        }

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                binding.etEmail.error = "Valid email is required"
                return@setOnClickListener
            }
            if (password.isEmpty()) {
                binding.etPassword.error = "Password is required"
                return@setOnClickListener
            }

            // Verify with SharedPreferences
            val prefs = requireActivity().getSharedPreferences("JenuGumpuAuth", Context.MODE_PRIVATE)
            val storedEmail = prefs.getString("EMAIL", null)
            val storedPassword = prefs.getString("PASSWORD", null)

            if (email == storedEmail && password == storedPassword) {
                Toast.makeText(requireContext(), "Login Successful!", Toast.LENGTH_SHORT).show()
                findNavController().navigate(R.id.action_loginFragment_to_onboardingFragment)
            } else {
                Toast.makeText(requireContext(), "Invalid credentials! Please register if you haven't.", Toast.LENGTH_LONG).show()
            }
        }

        binding.tvRegister.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_registerFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
