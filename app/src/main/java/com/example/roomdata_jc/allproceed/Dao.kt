package com.example.roomdata_jc.allproceed

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface myDao {

    @Insert
    suspend fun inserttask(ts : Mydata)


    @Query("SELECT * FROM users ")

    fun gettasks() : Flow<List<Mydata>>

}