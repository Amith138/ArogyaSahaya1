package com.healthcare.arogyasahaya.ui.emergency

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.healthcare.arogyasahaya.R
import com.healthcare.arogyasahaya.viewmodel.HealthViewModel

class EmergencyFragment : Fragment() {

    private lateinit var viewModel: HealthViewModel
    private lateinit var btnSOS: Button
    private lateinit var btnCallEmergency: Button
    private lateinit var btnCallContact: Button
    private lateinit var btnFindHospital: Button
    private lateinit var tvEmergencyContact: TextView
    private var emergencyContact: String = ""

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_emergency, container, false)
        
        btnSOS = view.findViewById(R.id.btn_sos)
        btnCallEmergency = view.findViewById(R.id.btn_call_emergency)
        btnCallContact = view.findViewById(R.id.btn_call_contact)
        btnFindHospital = view.findViewById(R.id.btn_find_hospital)
        tvEmergencyContact = view.findViewById(R.id.tv_emergency_contact)
        
        viewModel = ViewModelProvider(requireActivity())[HealthViewModel::class.java]
        
        observeData()
        setupButtons()
        
        return view
    }

    private fun observeData() {
        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            if (profile != null && profile.emergencyContact.isNotBlank()) {
                emergencyContact = profile.emergencyContact
                tvEmergencyContact.text = "Emergency Contact: $emergencyContact"
                btnCallContact.isEnabled = true
            } else {
                tvEmergencyContact.text = "No emergency contact set"
                btnCallContact.isEnabled = false
            }
        }
    }

    private fun setupButtons() {
        btnSOS.setOnClickListener {
            handleSOSClick()
        }
        
        btnCallEmergency.setOnClickListener {
            makePhoneCall("108") // Emergency number in India
        }
        
        btnCallContact.setOnClickListener {
            if (emergencyContact.isNotBlank()) {
                makePhoneCall(emergencyContact)
            }
        }

        btnFindHospital.setOnClickListener {
            findNearbyHospitals()
        }
    }

    private fun findNearbyHospitals() {
        val gmmIntentUri = Uri.parse("geo:0,0?q=hospitals")
        val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
        mapIntent.setPackage("com.google.android.apps.maps")
        if (mapIntent.resolveActivity(requireContext().packageManager) != null) {
            startActivity(mapIntent)
        } else {
            // Fallback to browser if maps not installed
            val browserIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            startActivity(browserIntent)
        }
    }

    private fun handleSOSClick() {
        // Show SOS confirmation
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("⚠️ SOS Alert")
            .setMessage("This will call your emergency contact and send an alert. Continue?")
            .setPositiveButton("Yes, Call") { _, _ ->
                if (emergencyContact.isNotBlank()) {
                    makePhoneCall(emergencyContact)
                } else {
                    makePhoneCall("108")
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun makePhoneCall(phoneNumber: String) {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.CALL_PHONE
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            val intent = Intent(Intent.ACTION_CALL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            try {
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "Unable to make call", Toast.LENGTH_SHORT).show()
            }
        } else {
            // Request permission or use ACTION_DIAL instead
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            startActivity(intent)
        }
    }
}
