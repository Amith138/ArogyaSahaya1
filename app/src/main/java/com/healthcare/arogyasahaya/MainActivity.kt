package com.healthcare.arogyasahaya

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.healthcare.arogyasahaya.ui.asha.AshaFragment
import com.healthcare.arogyasahaya.ui.emergency.EmergencyFragment
import com.healthcare.arogyasahaya.ui.home.HomeFragment
import com.healthcare.arogyasahaya.ui.pills.PillsFragment
import com.healthcare.arogyasahaya.ui.vitals.VitalsFragment
import com.healthcare.arogyasahaya.utils.NotificationHelper

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Create notification channels
        NotificationHelper.createNotificationChannels(this)

        // Request notification permission for Android 13+
        requestNotificationPermission()

        bottomNav = findViewById(R.id.bottom_navigation)
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_pills -> {
                    loadFragment(PillsFragment())
                    true
                }
                R.id.nav_vitals -> {
                    loadFragment(VitalsFragment())
                    true
                }
                R.id.nav_asha -> {
                    loadFragment(AshaFragment())
                    true
                }
                R.id.nav_emergency -> {
                    loadFragment(EmergencyFragment())
                    true
                }
                else -> false
            }
        }

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(Manifest.permission.POST_NOTIFICATIONS),
                    100
                )
            }
        }
    }
}
