package com.healthcare.arogyasahaya.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.healthcare.arogyasahaya.data.entity.VitalLog

@Dao
interface VitalLogDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(vitalLog: VitalLog)

    @Update
    suspend fun update(vitalLog: VitalLog)

    @Delete
    suspend fun delete(vitalLog: VitalLog)

    @Query("SELECT * FROM vital_logs ORDER BY date DESC")
    fun getAllVitalLogs(): LiveData<List<VitalLog>>

    @Query("SELECT * FROM vital_logs WHERE date >= :startDate ORDER BY date ASC")
    fun getVitalLogsAfter(startDate: Long): LiveData<List<VitalLog>>

    @Query("SELECT * FROM vital_logs ORDER BY date DESC LIMIT 7")
    fun getLast7VitalLogs(): LiveData<List<VitalLog>>

    @Query("DELETE FROM vital_logs")
    suspend fun deleteAll()
}
