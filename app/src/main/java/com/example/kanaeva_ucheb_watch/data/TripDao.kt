package com.example.kanaeva_ucheb_watch.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TripDao {

    @Query("SELECT * FROM trips ORDER BY id DESC")
    suspend fun getAll(): List<Trip>

    @Insert
    suspend fun insert(trip: Trip)

    @Delete
    suspend fun delete(trip: Trip)
}
