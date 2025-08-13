package com.example.roomdata_jc

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.roomdata_jc.allproceed.Mydata


import com.example.roomdata_jc.allproceed.myDao
import kotlinx.coroutines.flow.MutableStateFlow

import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class Myviewmodel(private val  usd : myDao) : ViewModel() {


    //the value of the _usr variable can be changed further , initially we've given 0(zero)  or emptyList()
    private val  _usr  = MutableStateFlow<List<Mydata>>(emptyList())  // private mutable state flow


                //  val musers : StateFlow<List<Mydata>> = _usr
                     //          or below

                    val musers = _usr.asStateFlow()         //publicly exposed as read-only state flow

   init {


       viewModelScope.launch {

          usd.gettasks().collect {
              //it - The type of the it parameter is List<Mydata>
              //it - takes the new values and assign to the _usr  variable
             _usr.value = it
          }

       }

   }

   // currently user define method for uses
   fun totaltasking(tss : String ){

      viewModelScope.launch {

         val tisk = Mydata(  0, tss)

         usd.inserttask(tisk)          //this is the Method from DAO interface

      }


   }





}


