package com.example.roomdata_jc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import com.example.roomdata_jc.allproceed.Instancemakig



class MainActivity : ComponentActivity() {

    private val db by lazy {
        Room.databaseBuilder(
            applicationContext ,
            Instancemakig::class.java ,
            "alltaskdb").build()
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

            val vimald = Myviewmodel(db.databse_dou())

        setContent {
            yourscreenMyviewmodel(vimald)
        }


        }
    }



@Composable
fun yourscreenMyviewmodel(vmdl : Myviewmodel = viewModel() ) {

    val brushh = Brush.horizontalGradient(listOf(Color.Red , Color.Blue))



        val  fetch_tasking by vmdl.musers.collectAsStateWithLifecycle()

    var addmaintask by remember { mutableStateOf("") }



    Column (
        Modifier.padding(vertical = 50.dp , horizontal = 20.dp) ,
        verticalArrangement = Arrangement.Center ,
        horizontalAlignment = Alignment.CenterHorizontally


    ){

        OutlinedTextField(
            value = addmaintask ,
            onValueChange = { addmaintask = it} ,
            label = {Text("Add Task .....")  } ,
            modifier =  Modifier.fillMaxWidth()

        )

        Spacer(Modifier.height(30.dp))


        Text("EAT,  SLEEP, CONQUER, REPEAT",
                fontFamily = FontFamily.Cursive,
                    fontSize = 24.sp ,
            style = TextStyle(brush = brushh , fontWeight = FontWeight.SemiBold )
           //  modifier =    Modifier.padding(10.dp)
                )


        Spacer(Modifier.height(30.dp))


        LazyColumn (
            Modifier.padding(7.dp)
                .height(500.dp)
                .width(350.dp)
                .background(color = Color.Transparent , shape = RoundedCornerShape(20.dp))
                .border(2.dp , brush = brushh ,shape = RoundedCornerShape(20.dp))
            ,
              horizontalAlignment = Alignment.CenterHorizontally ,
            verticalArrangement = Arrangement.spacedBy(9.dp),
            contentPadding = PaddingValues(15.dp)

        ) {

            items(fetch_tasking) { item ->


                Surface(
                    modifier = Modifier
                        .fillMaxWidth()

                        .border(1.dp , color = Color.Black , shape = RoundedCornerShape(12.dp))
                        .height(55.dp)
                    ,
                    color = Color.Transparent,
                    shape = RoundedCornerShape(12.dp),



                ){
                    val  scrollState = rememberScrollState()

                    Text(
                        item.task,
                        fontSize = 15.sp,
                        style = MaterialTheme.typography.bodyLarge,
                        modifier =  Modifier.padding(10.dp)
                            .verticalScroll(scrollState)

                    )



                }






            }


        }

        Spacer(Modifier.height(15.dp))
         

        Button(
            onClick = {
                if (addmaintask.isNotEmpty()) {

                    vmdl.totaltasking(addmaintask)
                    addmaintask = " "
                }

            }//onclick



            , Modifier.width(320.dp).height(55.dp)
                .border(
                    width = 2.dp,  shape = RoundedCornerShape(18.dp),
                    brush = brushh
                )

            ,
            colors = ButtonDefaults.buttonColors(Color.Transparent),




        )

        {
            Text("SAVE"  , style = TextStyle(brush = brushh , fontWeight = FontWeight.SemiBold , fontSize = 20.sp) )
        }       //Button



    }//Column






}




