package com.example.roomdata_jc.allproceed

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class Mydata(

    @PrimaryKey(autoGenerate = true)
    var id : Int = 0 ,
    var task : String

)
