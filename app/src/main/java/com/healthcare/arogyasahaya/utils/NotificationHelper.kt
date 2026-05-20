package com.healthcare.arogyasahaya.utils

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.RingtoneManager
import android.os.Build
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.healthcare.arogyasahaya.MainActivity
import com.healthcare.arogyasahaya.R

object NotificationHelper {
    
    private const val CHANNEL_ID_MEDICATION = "medication_reminders"
    private const val CHANNEL_ID_ASHA = "asha_events"
    private const val CHANNEL_ID_EMERGENCY = "emergency_alerts"
    
    fun createNotificationChannels(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            
            // Medication Channel
            val medicationChannel = NotificationChannel(
                CHANNEL_ID_MEDICATION,
                "Medication Reminders",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Reminders for medication intake"
                enableVibration(true)
                vibrationPattern = longArrayOf(0, 500, 250, 500)
            }
            
            // ASHA Events Channel
            val ashaChannel = NotificationChannel(
                CHANNEL_ID_ASHA,
                "ASHA Health Events",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "Reminders for health camp visits"
            }
            
            // Emergency Channel
            val emergencyChannel = NotificationChannel(
                CHANNEL_ID_EMERGENCY,
                "Emergency Alerts",
                NotificationManager.IMPORTANCE_HIGH
            ).apply {
                description = "Emergency SOS alerts"
            }
            
            notificationManager.createNotificationChannel(medicationChannel)
            notificationManager.createNotificationChannel(ashaChannel)
            notificationManager.createNotificationChannel(emergencyChannel)
        }
    }
    
    fun showMedicationNotification(context: Context, medicationName: String) {
        if (!checkNotificationPermission(context)) return
        
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        
        val notification = NotificationCompat.Builder(context, CHANNEL_ID_MEDICATION)
            .setSmallIcon(R.drawable.ic_pill)
            .setContentTitle("💊 Medicine Reminder")
            .setContentText("Time to take: $medicationName")
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("It's time to take your medicine: $medicationName\n\nPlease take it as prescribed."))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_REMINDER)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION))
            .setVibrate(longArrayOf(0, 500, 250, 500))
            .build()
        
        val notificationId = medicationName.hashCode()
        NotificationManagerCompat.from(context).notify(notificationId, notification)
    }
    
    fun showAshaEventNotification(context: Context, eventName: String) {
        if (!checkNotificationPermission(context)) return
        
        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE
        )
        
        val notification = NotificationCompat.Builder(context, CHANNEL_ID_ASHA)
            .setSmallIcon(R.drawable.ic_calendar)
            .setContentTitle("🏥 Health Camp Reminder")
            .setContentText("Upcoming: $eventName")
            .setStyle(NotificationCompat.BigTextStyle()
                .bigText("Reminder: $eventName\n\nYour health camp visit is coming up in 1 hour."))
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()
        
        val notificationId = 20000 + eventName.hashCode()
        NotificationManagerCompat.from(context).notify(notificationId, notification)
    }
    
    private fun checkNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }
}
