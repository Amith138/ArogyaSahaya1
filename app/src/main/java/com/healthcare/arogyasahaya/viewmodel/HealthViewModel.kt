package com.healthcare.arogyasahaya.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.healthcare.arogyasahaya.data.database.AppDatabase
import com.healthcare.arogyasahaya.data.entity.*
import com.healthcare.arogyasahaya.data.repository.HealthRepository
import kotlinx.coroutines.launch

class HealthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: HealthRepository
    
    val userProfile: LiveData<UserProfile?>
    val allMedications: LiveData<List<Medication>>
    val allVitalLogs: LiveData<List<VitalLog>>
    val last7VitalLogs: LiveData<List<VitalLog>>
    val allAshaEvents: LiveData<List<AshaEvent>>
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = HealthRepository(
            database.userProfileDao(),
            database.medicationDao(),
            database.vitalLogDao(),
            database.ashaEventDao()
        )
        
        userProfile = repository.userProfile
        allMedications = repository.allMedications
        allVitalLogs = repository.allVitalLogs
        last7VitalLogs = repository.last7VitalLogs
        allAshaEvents = repository.allAshaEvents
    }
    
    // User Profile
    fun insertUserProfile(profile: UserProfile) = viewModelScope.launch {
        repository.insertUserProfile(profile)
    }
    
    fun updateUserProfile(profile: UserProfile) = viewModelScope.launch {
        repository.updateUserProfile(profile)
    }
    
    // Medications
    fun insertMedication(medication: Medication) = viewModelScope.launch {
        repository.insertMedication(medication)
    }
    
    fun updateMedication(medication: Medication) = viewModelScope.launch {
        repository.updateMedication(medication)
    }
    
    fun deleteMedication(medication: Medication) = viewModelScope.launch {
        repository.deleteMedication(medication)
    }
    
    // Vital Logs
    fun insertVitalLog(vitalLog: VitalLog) = viewModelScope.launch {
        repository.insertVitalLog(vitalLog)
    }
    
    fun updateVitalLog(vitalLog: VitalLog) = viewModelScope.launch {
        repository.updateVitalLog(vitalLog)
    }
    
    fun deleteVitalLog(vitalLog: VitalLog) = viewModelScope.launch {
        repository.deleteVitalLog(vitalLog)
    }
    
    fun getVitalLogsAfter(startDate: Long): LiveData<List<VitalLog>> {
        return repository.getVitalLogsAfter(startDate)
    }
    
    // ASHA Events
    fun insertAshaEvent(event: AshaEvent) = viewModelScope.launch {
        repository.insertAshaEvent(event)
    }
    
    fun updateAshaEvent(event: AshaEvent) = viewModelScope.launch {
        repository.updateAshaEvent(event)
    }
    
    fun deleteAshaEvent(event: AshaEvent) = viewModelScope.launch {
        repository.deleteAshaEvent(event)
    }
    
    fun getUpcomingAshaEvents(currentTime: Long): LiveData<List<AshaEvent>> {
        return repository.getUpcomingAshaEvents(currentTime)
    }
}
