package com.healthcare.arogyasahaya.ui.pills

import android.app.AlertDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.data.entity.Medication
import com.healthcare.arogyasahaya.utils.AlarmScheduler
import com.healthcare.arogyasahaya.viewmodel.HealthViewModel
import java.util.*

class PillsFragment : Fragment() {

    private lateinit var viewModel: HealthViewModel
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: MedicationAdapter
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_pills, container, false)
        
        recyclerView = view.findViewById(R.id.rv_medications)
        fabAdd = view.findViewById(R.id.fab_add_medication)
        
        viewModel = ViewModelProvider(requireActivity())[HealthViewModel::class.java]
        
        setupRecyclerView()
        observeData()
        
        fabAdd.setOnClickListener {
            showAddMedicationDialog()
        }
        
        return view
    }

    private fun setupRecyclerView() {
        adapter = MedicationAdapter(
            onEditClick = { medication -> showEditMedicationDialog(medication) },
            onDeleteClick = { medication -> deleteMedication(medication) }
        )
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = adapter
    }

    private fun observeData() {
        viewModel.allMedications.observe(viewLifecycleOwner) { medications ->
            adapter.submitList(medications)
        }
    }

    private fun showAddMedicationDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_medication, null)
        val etName = dialogView.findViewById<EditText>(R.id.et_medicine_name)
        val etDosage = dialogView.findViewById<EditText>(R.id.et_dosage)
        val cbMorning = dialogView.findViewById<CheckBox>(R.id.cb_morning)
        val cbAfternoon = dialogView.findViewById<CheckBox>(R.id.cb_afternoon)
        val cbNight = dialogView.findViewById<CheckBox>(R.id.cb_night)
        val btnMorningTime = dialogView.findViewById<Button>(R.id.btn_morning_time)
        val btnAfternoonTime = dialogView.findViewById<Button>(R.id.btn_afternoon_time)
        val btnNightTime = dialogView.findViewById<Button>(R.id.btn_night_time)
        
        var morningTime = "08:00"
        var afternoonTime = "14:00"
        var nightTime = "21:00"
        
        btnMorningTime.setOnClickListener {
            showTimePicker { hour, minute ->
                morningTime = String.format("%02d:%02d", hour, minute)
                btnMorningTime.text = morningTime
            }
        }
        
        btnAfternoonTime.setOnClickListener {
            showTimePicker { hour, minute ->
                afternoonTime = String.format("%02d:%02d", hour, minute)
                btnAfternoonTime.text = afternoonTime
            }
        }
        
        btnNightTime.setOnClickListener {
            showTimePicker { hour, minute ->
                nightTime = String.format("%02d:%02d", hour, minute)
                btnNightTime.text = nightTime
            }
        }

        AlertDialog.Builder(requireContext())
            .setTitle("Add Medication")
            .setView(dialogView)
            .setPositiveButton("Add") { _, _ ->
                val name = etName.text.toString()
                val dosage = etDosage.text.toString()
                
                if (name.isNotBlank()) {
                    val frequency = buildString {
                        if (cbMorning.isChecked) append("Morning,")
                        if (cbAfternoon.isChecked) append("Afternoon,")
                        if (cbNight.isChecked) append("Night,")
                    }.trimEnd(',')
                    
                    val medication = Medication(
                        medicineName = name,
                        dosage = dosage,
                        frequency = frequency,
                        timeMorning = if (cbMorning.isChecked) morningTime else "",
                        timeAfternoon = if (cbAfternoon.isChecked) afternoonTime else "",
                        timeNight = if (cbNight.isChecked) nightTime else ""
                    )
                    
                    viewModel.insertMedication(medication)
                    
                    // Schedule alarms
                    scheduleAlarmsForMedication(medication)
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showEditMedicationDialog(medication: Medication) {
        // Similar to add dialog but pre-filled with medication data
        Toast.makeText(requireContext(), "Edit: ${medication.medicineName}", Toast.LENGTH_SHORT).show()
    }

    private fun deleteMedication(medication: Medication) {
        AlertDialog.Builder(requireContext())
            .setTitle("Delete Medication")
            .setMessage("Are you sure you want to delete ${medication.medicineName}?")
            .setPositiveButton("Delete") { _, _ ->
                viewModel.deleteMedication(medication)
                // Cancel alarms
                cancelAlarmsForMedication(medication)
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showTimePicker(onTimeSet: (Int, Int) -> Unit) {
        val calendar = Calendar.getInstance()
        TimePickerDialog(
            requireContext(),
            { _, hour, minute ->
                onTimeSet(hour, minute)
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        ).show()
    }

    private fun scheduleAlarmsForMedication(medication: Medication) {
        if (medication.timeMorning.isNotEmpty()) {
            val parts = medication.timeMorning.split(":")
            AlarmScheduler.scheduleMedicationAlarm(
                requireContext(),
                medication.id,
                medication.medicineName,
                parts[0].toInt(),
                parts[1].toInt()
            )
        }
        if (medication.timeAfternoon.isNotEmpty()) {
            val parts = medication.timeAfternoon.split(":")
            AlarmScheduler.scheduleMedicationAlarm(
                requireContext(),
                medication.id,
                medication.medicineName,
                parts[0].toInt(),
                parts[1].toInt()
            )
        }
        if (medication.timeNight.isNotEmpty()) {
            val parts = medication.timeNight.split(":")
            AlarmScheduler.scheduleMedicationAlarm(
                requireContext(),
                medication.id,
                medication.medicineName,
                parts[0].toInt(),
                parts[1].toInt()
            )
        }
    }

    private fun cancelAlarmsForMedication(medication: Medication) {
        // Implementation for canceling alarms
    }
}
