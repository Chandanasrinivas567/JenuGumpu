package com.jenugroup.app.ui.features

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentAiAssistantBinding

class AiAssistantFragment : Fragment() {
    private var _binding: FragmentAiAssistantBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAiAssistantBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSend.setOnClickListener {
            val userText = binding.etChatInput.text.toString().trim()
            if (userText.isNotEmpty()) {
                addMessageToChat(userText, isUser = true)
                binding.etChatInput.text.clear()
                
                // Simulate AI typing delay
                Handler(Looper.getMainLooper()).postDelayed({
                    val response = getProjectAiResponse(userText)
                    addMessageToChat(response, isUser = false)
                }, 800)
            }
        }
    }

    private fun addMessageToChat(message: String, isUser: Boolean) {
        val textView = TextView(requireContext()).apply {
            text = message
            textSize = 16f
            setPadding(32, 24, 32, 24)
            setTextColor(if (isUser) Color.WHITE else Color.parseColor("#E65100"))
            
            setBackgroundResource(R.drawable.rounded_bg_white)
            backgroundTintList = android.content.res.ColorStateList.valueOf(if (isUser) Color.parseColor("#FF9800") else Color.parseColor("#FFF3E0"))
            
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = if (isUser) Gravity.END else Gravity.START
                setMargins(
                    if (isUser) 100 else 0,
                    16,
                    if (isUser) 0 else 100,
                    16
                )
            }
            layoutParams = params
            elevation = 2f
        }

        binding.chatContainer.addView(textView)
        
        binding.chatScrollView.post {
            binding.chatScrollView.fullScroll(View.FOCUS_DOWN)
        }
    }

    private fun getProjectAiResponse(query: String): String {
        val q = query.lowercase()
        return when {
            // General Greetings
            q.contains("hi") || q.contains("hello") || q.contains("hey") -> 
                "Hello! I am your Jenu Gumpu AI Assistant. I can answer any question related to our platform features like Batch Tracking, Price Monitor, Harvest Log, Marketplace, Purity Verification, and more. What do you need help with?"
            q.contains("name") || q.contains("who are you") -> 
                "I am the Jenu Gumpu offline AI Assistant. My knowledge base contains complete details about this rural honey producer project."
            q.contains("explain") || q.contains("about project") || q.contains("what is jenu") -> 
                "Jenu Gumpu is a comprehensive platform for rural honey producers. It offers blockchain traceability, AI market price predictions, harvest logging, hive adoption, purity verification, and a direct-to-buyer marketplace to eliminate middlemen."

            // Price Monitor
            q.contains("price") || q.contains("market") || q.contains("trend") || q.contains("cost") || q.contains("predict") -> 
                "The Price Monitor uses AI to predict optimal selling prices for different honey types (like Acacia or Multiflora). It analyzes market trends to help you sell your batches at the highest profit margin. You can access it from the dashboard."

            // Batch Tracking & Trace Origin
            q.contains("batch") || q.contains("track") || q.contains("qr") -> 
                "Batch Tracking allows you to manage honey batches with unique QR codes. Buyers can scan these codes in the 'Trace Origin' feature to view the complete blockchain history of the honey, ensuring trust and authenticity."
            q.contains("trace") || q.contains("origin") || q.contains("history") -> 
                "The Trace Origin feature allows anyone to verify the journey of a honey batch from the hive to the bottle. It displays blockchain-verified timestamps of harvesting, processing, and shipping."

            // Harvest Log & Adopt Hive
            q.contains("harvest") || q.contains("log") || q.contains("yield") -> 
                "The Harvest Log is where you record your daily or weekly honey collection. Logging consistently helps our AI calculate your average yield and predict future earnings based on current market prices."
            q.contains("hive") || q.contains("adopt") || q.contains("bee") -> 
                "The Adopt/Manage Hive feature helps you track the health and status of your bee colonies. You can monitor forage quality, weather impacts, and disease alerts to keep your hives productive."

            // Marketplace (Cart, Checkout, Orders, Wishlist)
            q.contains("market") || q.contains("buy") || q.contains("sell") || q.contains("shop") -> 
                "The Marketplace connects producers directly with consumers. You can list your verified honey batches here, bypassing middlemen to get premium prices."
            q.contains("cart") || q.contains("checkout") || q.contains("pay") -> 
                "The Cart allows buyers to manage their selected honey products. Checkout handles secure payments and collects shipping details, processing transactions directly to the producer's account."
            q.contains("order") || q.contains("shipping") -> 
                "You can view all your incoming and outgoing shipments in the Orders section. It tracks fulfillment status and provides shipping updates to the customer."
            q.contains("wishlist") || q.contains("save") -> 
                "The Wishlist allows buyers to save specific honey batches or producer profiles for future purchases. It helps producers gauge interest in their upcoming harvests."

            // Verify Purity & Grading
            q.contains("pure") || q.contains("purity") || q.contains("fake") || q.contains("adulter") -> 
                "Verify Purity is a critical feature! It uses visual AI and spectrometer data logs to detect adulteration. Passing this verification grants your batch a 'Verified Pure' badge, which commands higher prices on the marketplace."
            q.contains("grade") || q.contains("quality") || q.contains("grading") -> 
                "The Grading feature classifies your honey based on moisture content, color, and pollen count. Higher grades (like Grade A) automatically fetch better AI price recommendations."

            // Auth & Settings
            q.contains("login") || q.contains("register") || q.contains("account") || q.contains("password") -> 
                "You can manage your authentication in the Login/Register screens. For security, Jenu Gumpu requires verified profiles before you can list batches on the marketplace."
            q.contains("setting") || q.contains("profile") || q.contains("notification") -> 
                "The Notifications section alerts you about new marketplace orders, sudden market price changes, and purity verification results. You can configure these in your Profile settings."

            // Fallback
            else -> 
                "That's a very specific question! While I am fully loaded with knowledge about Jenu Gumpu's features (Marketplace, Batch Tracking, Price Monitor, Purity Scanner, Harvest Logs), I don't have a specific answer for that. Could you ask about one of our core features?"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
