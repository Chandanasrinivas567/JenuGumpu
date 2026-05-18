package com.jenugroup.app.ui.marketplace

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.jenugroup.app.R
import com.jenugroup.app.databinding.FragmentNotificationsBinding

class NotificationsFragment : Fragment() {
    private var _binding: FragmentNotificationsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        // Link back to the Producer Dashboard
        binding.btnProducerDashboard.setOnClickListener {
            findNavController().navigate(R.id.dashboardFragment)
        }

        binding.btnEditProfile.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_notifications_to_profileCreationFragment)
        }
    }

    private fun setupRecyclerView() {
        val notifications = listOf(
            NotificationItem(
                title = "Smart Alert: Price Surge!",
                message = "Market price for Acacia Honey increased by ₹35/kg today. Consider selling your stock now to maximize profit.",
                time = "Just now",
                imageResId = R.drawable.splash_logo,
                actionId = R.id.priceMonitorFragment
            ),
            NotificationItem(
                title = "New Feature: Blockchain Traceability",
                message = "You can now trace the exact origin and purity of your honey batch using our new blockchain integration.",
                time = "2 hours ago",
                imageResId = R.drawable.splash_logo,
                actionId = R.id.traceOriginFragment
            ),
            NotificationItem(
                title = "New Honey Type Available!",
                message = "Wild Forest Honey is now in stock. Experience the rich, multi-floral taste harvested by tribal communities.",
                time = "1 day ago",
                imageResId = R.drawable.wildflower_honey
            ),
            NotificationItem(
                title = "Feature Update: Adopt a Hive",
                message = "Sponsor a beehive and get regular updates plus a share of the harvest! Tap here to learn more.",
                time = "3 days ago",
                imageResId = R.drawable.splash_logo,
                actionId = R.id.adoptHiveFragment
            ),
            NotificationItem(
                title = "Restock Alert: Litchi Honey",
                message = "Your favorite Litchi Honey is back in stock in limited quantities.",
                time = "5 days ago",
                imageResId = R.drawable.litchi_honey
            )
        )

        val adapter = NotificationAdapter(notifications) { item ->
            if (item.actionId != null) {
                findNavController().navigate(item.actionId)
            } else {
                Toast.makeText(context, "Clicked: ${item.title}", Toast.LENGTH_SHORT).show()
            }
        }

        binding.notificationsRecyclerView.layoutManager = LinearLayoutManager(context)
        binding.notificationsRecyclerView.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
