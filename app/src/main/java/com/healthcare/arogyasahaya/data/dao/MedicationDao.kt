package com.healthcare.arogyasahaya.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.healthcare.arogyasahaya.data.entity.Medication

@Dao
interface MedicationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(medication: Medication)

    @Update
    suspend fun update(medication: Medication)

    @Delete
    suspend fun delete(medication: Medication)

    @Query("SELECT * FROM medications WHERE isActive = 1 ORDER BY medicineName ASC")
    fun getAllActiveMedications(): LiveData<List<Medication>>

    @Query("SELECT * FROM medications ORDER BY medicineName ASC")
    fun getAllMedications(): LiveData<List<Medication>>

    @Query("SELECT * FROM medications WHERE id = :medId")
    suspend fun getMedicationById(medId: Int): Medication?

    @Query("DELETE FROM medications")
    suspend fun deleteAll()
}
