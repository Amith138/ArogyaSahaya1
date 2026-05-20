package com.healthcare.arogyasahaya.data.repository

import androidx.lifecycle.LiveData
import com.healthcare.arogyasahaya.data.dao.*
import com.healthcare.arogyasahaya.data.entity.*

class HealthRepository(
    private val userProfileDao: UserProfileDao,
    private val medicationDao: MedicationDao,
    private val vitalLogDao: VitalLogDao,
    private val ashaEventDao: AshaEventDao
) {
    // User Profile
    val userProfile: LiveData<UserProfile?> = userProfileDao.getProfile()
    
    suspend fun insertUserProfile(profile: UserProfile) = userProfileDao.insert(profile)
    suspend fun updateUserProfile(profile: UserProfile) = userProfileDao.update(profile)
    suspend fun getUserProfileDirect() = userProfileDao.getProfileDirect()

    // Medications
    val allActiveMedications: LiveData<List<Medication>> = medicationDao.getAllActiveMedications()
    val allMedications: LiveData<List<Medication>> = medicationDao.getAllMedications()
    
    suspend fun insertMedication(medication: Medication) = medicationDao.insert(medication)
    suspend fun updateMedication(medication: Medication) = medicationDao.update(medication)
    suspend fun deleteMedication(medication: Medication) = medicationDao.delete(medication)
    suspend fun getMedicationById(id: Int) = medicationDao.getMedicationById(id)

    // Vital Logs
    val allVitalLogs: LiveData<List<VitalLog>> = vitalLogDao.getAllVitalLogs()
    val last7VitalLogs: LiveData<List<VitalLog>> = vitalLogDao.getLast7VitalLogs()
    
    suspend fun insertVitalLog(vitalLog: VitalLog) = vitalLogDao.insert(vitalLog)
    suspend fun updateVitalLog(vitalLog: VitalLog) = vitalLogDao.update(vitalLog)
    suspend fun deleteVitalLog(vitalLog: VitalLog) = vitalLogDao.delete(vitalLog)
    fun getVitalLogsAfter(startDate: Long) = vitalLogDao.getVitalLogsAfter(startDate)

    // ASHA Events
    val allAshaEvents: LiveData<List<AshaEvent>> = ashaEventDao.getAllEvents()
    
    suspend fun insertAshaEvent(event: AshaEvent) = ashaEventDao.insert(event)
    suspend fun updateAshaEvent(event: AshaEvent) = ashaEventDao.update(event)
    suspend fun deleteAshaEvent(event: AshaEvent) = ashaEventDao.delete(event)
    fun getUpcomingAshaEvents(currentTime: Long) = ashaEventDao.getUpcomingEvents(currentTime)
}
