package com.jenugroup.app.ui.marketplace

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jenugroup.app.R

data class NotificationItem(
    val title: String,
    val message: String,
    val time: String,
    val imageResId: Int,
    val actionId: Int? = null
)

class NotificationAdapter(
    private val notifications: List<NotificationItem>,
    private val onNotificationClick: (NotificationItem) -> Unit
) : RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder>() {

    class NotificationViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleText: TextView = view.findViewById(R.id.notificationTitle)
        val messageText: TextView = view.findViewById(R.id.notificationMessage)
        val timeText: TextView = view.findViewById(R.id.notificationTime)
        val iconImage: ImageView = view.findViewById(R.id.notificationIcon)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotificationViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notification, parent, false)
        return NotificationViewHolder(view)
    }

    override fun onBindViewHolder(holder: NotificationViewHolder, position: Int) {
        val item = notifications[position]
        holder.titleText.text = item.title
        holder.messageText.text = item.message
        holder.timeText.text = item.time
        holder.iconImage.setImageResource(item.imageResId)

        holder.itemView.setOnClickListener {
            onNotificationClick(item)
        }
    }

    override fun getItemCount() = notifications.size
}
