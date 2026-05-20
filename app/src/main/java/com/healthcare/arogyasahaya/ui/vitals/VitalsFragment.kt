package com.healthcare.arogyasahaya.ui.vitals

import android.app.AlertDialog
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.data.entity.VitalLog
import com.healthcare.arogyasahaya.viewmodel.HealthViewModel
import java.text.SimpleDateFormat
import java.util.*

class VitalsFragment : Fragment() {

    private lateinit var viewModel: HealthViewModel
    private lateinit var chartBP: LineChart
    private lateinit var chartHR: LineChart
    private lateinit var fabAdd: FloatingActionButton

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_vitals, container, false)
        
        chartBP = view.findViewById(R.id.chart_blood_pressure)
        chartHR = view.findViewById(R.id.chart_heart_rate)
        fabAdd = view.findViewById(R.id.fab_add_vital)
        
        viewModel = ViewModelProvider(requireActivity())[HealthViewModel::class.java]
        
        setupCharts()
        observeData()
        
        fabAdd.setOnClickListener {
            showAddVitalDialog()
        }
        
        return view
    }

    private fun setupCharts() {
        setupChart(chartBP, "Blood Pressure (7 Days)")
        setupChart(chartHR, "Heart Rate (7 Days)")
    }

    private fun setupChart(chart: LineChart, description: String) {
        chart.apply {
            this.description.text = description
            this.description.textSize = 14f
            this.description.textColor = Color.parseColor("#333333")
            setTouchEnabled(true)
            isDragEnabled = true
            setScaleEnabled(true)
            setPinchZoom(true)
            setBackgroundColor(Color.WHITE)
            
            xAxis.apply {
                position = XAxis.XAxisPosition.BOTTOM
                textSize = 12f
                textColor = Color.parseColor("#666666")
                setDrawGridLines(false)
            }
            
            axisLeft.apply {
                textSize = 12f
                textColor = Color.parseColor("#666666")
                setDrawGridLines(true)
                gridColor = Color.parseColor("#EEEEEE")
            }
            
            axisRight.isEnabled = false
            legend.textSize = 12f
        }
    }

    private fun observeData() {
        viewModel.last7VitalLogs.observe(viewLifecycleOwner) { logs ->
            if (logs.isNotEmpty()) {
                updateBloodPressureChart(logs.reversed())
                updateHeartRateChart(logs.reversed())
            }
        }
    }

    private fun updateBloodPressureChart(logs: List<VitalLog>) {
        val systolicEntries = mutableListOf<Entry>()
        val diastolicEntries = mutableListOf<Entry>()
        
        logs.forEachIndexed { index, log ->
            if (log.bloodPressureSystolic > 0) {
                systolicEntries.add(Entry(index.toFloat(), log.bloodPressureSystolic.toFloat()))
                diastolicEntries.add(Entry(index.toFloat(), log.bloodPressureDiastolic.toFloat()))
            }
        }
        
        if (systolicEntries.isNotEmpty()) {
            val systolicDataSet = LineDataSet(systolicEntries, "Systolic").apply {
                color = Color.parseColor("#E74C3C")
                setCircleColor(Color.parseColor("#E74C3C"))
                lineWidth = 3f
                circleRadius = 5f
                setDrawValues(true)
                valueTextSize = 10f
                valueTextColor = Color.parseColor("#333333")
            }
            
            val diastolicDataSet = LineDataSet(diastolicEntries, "Diastolic").apply {
                color = Color.parseColor("#3498DB")
                setCircleColor(Color.parseColor("#3498DB"))
                lineWidth = 3f
                circleRadius = 5f
                setDrawValues(true)
                valueTextSize = 10f
                valueTextColor = Color.parseColor("#333333")
            }
            
            chartBP.data = LineData(systolicDataSet, diastolicDataSet)
            chartBP.invalidate()
        }
    }

    private fun updateHeartRateChart(logs: List<VitalLog>) {
        val hrEntries = mutableListOf<Entry>()
        
        logs.forEachIndexed { index, log ->
            if (log.heartRate > 0) {
                hrEntries.add(Entry(index.toFloat(), log.heartRate.toFloat()))
            }
        }
        
        if (hrEntries.isNotEmpty()) {
            val hrDataSet = LineDataSet(hrEntries, "Heart Rate (bpm)").apply {
                color = Color.parseColor("#2ECC71")
                setCircleColor(Color.parseColor("#2ECC71"))
                lineWidth = 3f
                circleRadius = 5f
                setDrawValues(true)
                valueTextSize = 10f
                valueTextColor = Color.parseColor("#333333")
            }
            
            chartHR.data = LineData(hrDataSet)
            chartHR.invalidate()
        }
    }

    private fun showAddVitalDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_add_vital, null)
        val etSystolic = dialogView.findViewById<EditText>(R.id.et_systolic)
        val etDiastolic = dialogView.findViewById<EditText>(R.id.et_diastolic)
        val etHeartRate = dialogView.findViewById<EditText>(R.id.et_heart_rate)
        val etGlucose = dialogView.findViewById<EditText>(R.id.et_glucose)

        AlertDialog.Builder(requireContext())
            .setTitle("Add Vital Log")
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                val systolic = etSystolic.text.toString().toIntOrNull() ?: 0
                val diastolic = etDiastolic.text.toString().toIntOrNull() ?: 0
                val heartRate = etHeartRate.text.toString().toIntOrNull() ?: 0
                val glucose = etGlucose.text.toString().toFloatOrNull() ?: 0f
                
                val vitalLog = VitalLog(
                    date = System.currentTimeMillis(),
                    bloodPressureSystolic = systolic,
                    bloodPressureDiastolic = diastolic,
                    heartRate = heartRate,
                    glucoseLevel = glucose
                )
                
                viewModel.insertVitalLog(vitalLog)
                Toast.makeText(requireContext(), "Vital log saved", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}
