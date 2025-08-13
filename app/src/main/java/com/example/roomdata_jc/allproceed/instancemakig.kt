package com.example.roomdata_jc.allproceed


import androidx.room.Database

import androidx.room.RoomDatabase


@Database([Mydata::class] , version = 1)

abstract class Instancemakig : RoomDatabase() {


    abstract fun databse_dou(): myDao


}


