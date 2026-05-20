package com.healthcare.arogyasahaya.ui.asha

import android.content.Intent
import android.graphics.Paint
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.data.entity.AshaEvent
import java.text.SimpleDateFormat
import java.util.*

class AshaEventAdapter(
    private val onCompleteClick: (AshaEvent) -> Unit,
    private val onDeleteClick: (AshaEvent) -> Unit
) : ListAdapter<AshaEvent, AshaEventAdapter.ViewHolder>(DiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_asha_event, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvEventName: TextView = itemView.findViewById(R.id.tv_event_name)
        private val tvEventDate: TextView = itemView.findViewById(R.id.tv_event_date)
        private val tvLocation: TextView = itemView.findViewById(R.id.tv_location)
        private val btnComplete: Button = itemView.findViewById(R.id.btn_complete)
        private val btnDelete: ImageButton = itemView.findViewById(R.id.btn_delete)

        fun bind(event: AshaEvent) {
            tvEventName.text = event.eventName
            
            val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
            tvEventDate.text = dateFormat.format(Date(event.eventDate))
            
            tvLocation.text = "📍 ${event.location}"
            
            tvLocation.setOnClickListener {
                if (event.location.isNotBlank()) {
                    val gmmIntentUri = Uri.parse("geo:0,0?q=${Uri.encode(event.location)}")
                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    if (mapIntent.resolveActivity(itemView.context.packageManager) != null) {
                        itemView.context.startActivity(mapIntent)
                    } else {
                        // Fallback to browser
                        val browserIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                        itemView.context.startActivity(browserIntent)
                    }
                }
            }
            
            if (event.isCompleted) {
                tvEventName.paintFlags = tvEventName.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
                btnComplete.isEnabled = false
                btnComplete.text = "✓ Completed"
            } else {
                tvEventName.paintFlags = tvEventName.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
                btnComplete.isEnabled = true
                btnComplete.text = "Mark Complete"
            }
            
            btnComplete.setOnClickListener { onCompleteClick(event) }
            btnDelete.setOnClickListener { onDeleteClick(event) }
        }
    }

    class DiffCallback : DiffUtil.ItemCallback<AshaEvent>() {
        override fun areItemsTheSame(oldItem: AshaEvent, newItem: AshaEvent): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: AshaEvent, newItem: AshaEvent): Boolean {
            return oldItem == newItem
        }
    }
}
