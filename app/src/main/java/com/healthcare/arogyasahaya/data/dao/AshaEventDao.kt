package com.healthcare.arogyasahaya.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.healthcare.arogyasahaya.data.entity.AshaEvent

@Dao
interface AshaEventDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(event: AshaEvent)

    @Update
    suspend fun update(event: AshaEvent)

    @Delete
    suspend fun delete(event: AshaEvent)

    @Query("SELECT * FROM asha_events ORDER BY eventDate ASC")
    fun getAllEvents(): LiveData<List<AshaEvent>>

    @Query("SELECT * FROM asha_events WHERE eventDate >= :currentTime AND isCompleted = 0 ORDER BY eventDate ASC")
    fun getUpcomingEvents(currentTime: Long): LiveData<List<AshaEvent>>

    @Query("DELETE FROM asha_events")
    suspend fun deleteAll()
}
