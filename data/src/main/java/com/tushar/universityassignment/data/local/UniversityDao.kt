package com.tushar.universityassignment.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction

@Dao
interface UniversityDao {

    @Query("SELECT * FROM universities")
    suspend fun getAll(): List<UniversityEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(universities: List<UniversityEntity>)

    @Query("DELETE FROM universities")
    suspend fun clearAll()

    @Transaction
    suspend fun replaceAll(universities: List<UniversityEntity>) {
        clearAll()
        insertAll(universities)
    }
}
