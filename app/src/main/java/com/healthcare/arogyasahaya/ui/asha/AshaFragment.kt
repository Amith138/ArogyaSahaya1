package com.healthcare.arogyasahaya.ui.asha

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.data.entity.AshaEvent
import com.healthcare.arogyasahaya.utils.AlarmScheduler
import com.healthcare.arogyasahaya.viewmodel.HealthViewModel
import java.util.*

class AshaFragment : Fragment() {

    private lateinit var viewModel: HealthViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: AshaEventAdapter
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_asha, container, false)
        
        recyclerView = view.findViewById(R.id.rv_asha_events)
        fabAdd = view.findViewById(R.id.fab_add_event)
        
        viewModel = ViewModelProvider(requireActivity())[HealthViewModel::class.java]
        
        setupRecyclerView()
        observeData()
        
        fabAdd.setOnClickListener {
            showAddEventDialog()
        }
        
        return view
    }

    private fun setupRecyclerView() {
        adapter = AshaEventAdapter(
            onCompleteClick = { event -> markEventComplete(event) },
            onDeleteClick = { event -> deleteEvent(event) }
        )
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.allAshaEvents.observe(viewLifecycleOwner) { events ->
            adapter.submitList(events)
        }
    }

    private fun showAddEventDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_asha_event, null)
        val etEventName = dialogView.findViewById<EditText>(R.id.et_event_name)
        val etLocation = dialogView.findViewById<EditText>(R.id.et_location)
        val etDescription = dialogView.findViewById<EditText>(R.id.et_description)
        
        val calendar = Calendar.getInstance()
        var selectedDate = calendar.timeInMillis
        
        val datePickerButton = dialogView.findViewById<android.widget.Button>(R.id.btn_select_date)
        val timePickerButton = dialogView.findViewById<android.widget.Button>(R.id.btn_select_time)
        
        datePickerButton.setOnClickListener {
            DatePickerDialog(
                requireContext(),
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    selectedDate = calendar.timeInMillis
                    datePickerButton.text = "$day/${month + 1}/$year"
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }
        
        timePickerButton.setOnClickListener {
            TimePickerDialog(
                requireContext(),
                { _, hour, minute ->
                    calendar.set(Calendar.HOUR_OF_DAY, hour)
                    calendar.set(Calendar.MINUTE, minute)
                    selectedDate = calendar.timeInMillis
                    timePickerButton.text = String.format("%02d:%02d", hour, minute)
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
            ).show()
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Add ASHA Event")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val name = etEventName.text.toString()
                val location = etLocation.text.toString()
                val description = etDescription.text.toString()
                
                if (name.isNotBlank()) {
                    val event = AshaEvent(
                        eventName = name,
                        eventDate = selectedDate,
                        location = location,
                        description = description
                    )
                    
                    viewModel.insertAshaEvent(event)
                    
                    // Schedule reminder
                    AlarmScheduler.scheduleAshaEventReminder(
                        requireContext(),
                        event.id,
                        event.eventName,
                        event.eventDate
                    )
                    
                    Toast.makeText(requireContext(), "Event added", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun markEventComplete(event: AshaEvent) {
        val updatedEvent = event.copy(isCompleted = true)
        viewModel.updateAshaEvent(updatedEvent)
        Toast.makeText(requireContext(), "Event marked as completed", Toast.LENGTH_SHORT).show()
    }

    private fun deleteEvent(event: AshaEvent) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Event")
            .setMessage("Are you sure you want to delete this event?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteAshaEvent(event)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
