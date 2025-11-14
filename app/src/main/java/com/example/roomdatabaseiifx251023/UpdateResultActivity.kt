package com.example.roomdatabaseiifx251023

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdatabaseiifx251023.ui.theme.RoomDatabaseIIFX251023Theme

class UpdateResultActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomDatabaseIIFX251023Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting3(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    UpdateShowResult(intent = intent)
                }
            }
        }
    }
}

@Composable
fun UpdateShowResult(
    modifier: Modifier = Modifier,
    intent: Intent
) {
//    val name: Int = intent.getIntExtra("intOptionIDSelected", 0)
    var name by remember() {
        mutableStateOf(intent.getStringExtra("name") ?: "") }
    var country by remember() {
        mutableStateOf(
            intent.getStringExtra(
                "country") ?: "")
    }
    var visited by remember() {

            mutableStateOf(
                intent.getBooleanExtra(
                    "boolVisited",false)
        )
    }

    val context = LocalContext.current
    var strVisited:String = "No"
    //val bundle: Bundle? = intent.extras
    if (visited == true) {
        strVisited = "Yes"
    }


    Column(
        Modifier
            .fillMaxWidth()
            .absolutePadding(10.dp, 100.dp, 10.dp, 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(20.dp))
      //  TextField(value = name, onValueChange = { name = it }, label = { Text("Destination") })
      //  TextField(value = country, onValueChange = { country = it }, label = { Text("Country") })
        Text("Destination name")
        Text(name)
        Text("Country")
        Text(country)
        Text("Destination visited:")
        Text(strVisited)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Destination name")
            Text(name)
        }
        /*
        Button(onClick = {

            var destination =
                TravelDestination(name = name, country = country, visited = boolVisited)
            viewModel.deleteOneDestination(selectedOption)
            name = ""
            country = ""
            visited = false
        }) {
            Text("Update Destination")
        }
        */
        Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            intentMainActivityy(context)
        }) {
            Text("Back to main activity")
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}