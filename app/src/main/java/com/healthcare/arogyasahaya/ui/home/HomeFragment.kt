package com.healthcare.arogyasahaya.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.viewmodel.HealthViewModel
import java.text.SimpleDateFormat
import java.util.*

class HomeFragment : Fragment() {

    private lateinit var viewModel: HealthViewModel
    private lateinit var tvWelcome: TextView
    private lateinit var tvUpcomingMeds: TextView
    private lateinit var tvUpcomingEvents: TextView
    private lateinit var tvRecentVitals: TextView

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)
        
        tvWelcome = view.findViewById(R.id.tv_welcome)
        tvUpcomingMeds = view.findViewById(R.id.tv_upcoming_meds)
        tvUpcomingEvents = view.findViewById(R.id.tv_upcoming_events)
        tvRecentVitals = view.findViewById(R.id.tv_recent_vitals)
        
        viewModel = ViewModelProvider(requireActivity())[HealthViewModel::class.java]
        
        observeData()
        
        return view
    }

    private fun observeData() {
        // Observe user profile
        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null) {
                tvWelcome.text = "Welcome, ${profile.name}!"
            } else {
                tvWelcome.text = "Welcome to Arogya Sahaya!"
            }
        }
        
        // Observe medications
        viewModel.allMedications.observe(viewLifecycleOwner) { medications ->
            val activeMeds = medications.filter { it.isActive }
            if (activeMeds.isNotEmpty()) {
                tvUpcomingMeds.text = "📋 You have ${activeMeds.size} active medication(s)"
            } else {
                tvUpcomingMeds.text = "📋 No medications scheduled"
            }
        }
        
        // Observe ASHA events
        viewModel.getUpcomingAshaEvents(System.currentTimeMillis())
            .observe(viewLifecycleOwner) { events ->
            if (events.isNotEmpty()) {
                val nextEvent = events.first()
                val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
                val dateStr = dateFormat.format(Date(nextEvent.eventDate))
                tvUpcomingEvents.text = "🏥 Next Event: ${nextEvent.eventName}\n$dateStr"
            } else {
                tvUpcomingEvents.text = "🏥 No upcoming health camps"
            }
        }
        
        // Observe vital logs
        viewModel.last7VitalLogs.observe(viewLifecycleOwner) { logs ->
            if (logs.isNotEmpty()) {
                val latest = logs.first()
                tvRecentVitals.text = buildString {
                    append("📊 Latest Vitals:\n")
                    if (latest.bloodPressureSystolic > 0) {
                        append("BP: ${latest.bloodPressureSystolic}/${latest.bloodPressureDiastolic}\n")
                    }
                    if (latest.heartRate > 0) {
                        append("Heart Rate: ${latest.heartRate} bpm\n")
                    }
                    if (latest.glucoseLevel > 0) {
                        append("Glucose: ${latest.glucoseLevel} mg/dL")
                    }
                }
            } else {
                tvRecentVitals.text = "📊 No vitals recorded yet"
            }
        }
    }
}
