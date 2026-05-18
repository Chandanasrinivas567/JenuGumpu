package com.jenugroup.app.ui.settings
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.AdapterView
import android.content.Context
import android.content.Intent
import androidx.fragment.app.Fragment
import com.jenugroup.app.databinding.FragmentSettingsBinding


class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val languages = arrayOf("English", "ಕನ್ನಡ (Kannada)", "हिंदी (Hindi)", "తెలుగు (Telugu)")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, languages)
        binding.spinnerLanguage.adapter = adapter

        val prefs = requireActivity().getSharedPreferences("JenuGumpuSettings", Context.MODE_PRIVATE)
        val currentLang = prefs.getString("APP_LANG", "en")
        when (currentLang) {
            "kn" -> binding.spinnerLanguage.setSelection(1)
            "hi" -> binding.spinnerLanguage.setSelection(2)
            "te" -> binding.spinnerLanguage.setSelection(3)
            else -> binding.spinnerLanguage.setSelection(0)
        }

        binding.spinnerLanguage.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedLang = when (position) {
                    1 -> "kn"
                    2 -> "hi"
                    3 -> "te"
                    else -> "en"
                }
                if (selectedLang != currentLang) {
                    prefs.edit().putString("APP_LANG", selectedLang).apply()
                    androidx.appcompat.app.AppCompatDelegate.setApplicationLocales(
                        androidx.core.os.LocaleListCompat.forLanguageTags(selectedLang)
                    )
                }
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }
        
        val isNotificationsOn = prefs.getBoolean("APP_NOTIFICATIONS", true)
        val isDarkModeOn = prefs.getBoolean("APP_DARK_MODE", false)

        binding.switchNotifications.isChecked = isNotificationsOn
        binding.switchDarkMode.isChecked = isDarkModeOn

        binding.switchNotifications.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("APP_NOTIFICATIONS", isChecked).apply()
            val status = if (isChecked) "enabled" else "disabled"
            android.widget.Toast.makeText(requireContext(), "Notifications $status", android.widget.Toast.LENGTH_SHORT).show()
        }

        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            prefs.edit().putBoolean("APP_DARK_MODE", isChecked).apply()
            if (isChecked) {
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                androidx.appcompat.app.AppCompatDelegate.setDefaultNightMode(androidx.appcompat.app.AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
