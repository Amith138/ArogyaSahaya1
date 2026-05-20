package com.healthcare.arogyasahaya.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.healthcare.arogyasahaya.data.entity.UserProfile

@Dao
interface UserProfileDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(profile: UserProfile)

    @Update
    suspend fun update(profile: UserProfile)

    @Query("SELECT * FROM user_profile LIMIT 1")
    fun getProfile(): LiveData<UserProfile?>

    @Query("SELECT * FROM user_profile LIMIT 1")
    suspend fun getProfileDirect(): UserProfile?

    @Query("DELETE FROM user_profile")
    suspend fun deleteAll()
}
