package com.healthcare.arogyasahaya.utils

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val type = intent.getStringExtra("TYPE") ?: return
        
        when (type) {
            "MEDICATION" -> {
                val medicationName = intent.getStringExtra("MEDICATION_NAME") ?: "Medicine"
                NotificationHelper.showMedicationNotification(
                    context,
                    medicationName
                )
            }
            "ASHA_EVENT" -> {
                val eventName = intent.getStringExtra("EVENT_NAME") ?: "Health Event"
                NotificationHelper.showAshaEventNotification(
                    context,
                    eventName
                )
            }
        }
    }
}
