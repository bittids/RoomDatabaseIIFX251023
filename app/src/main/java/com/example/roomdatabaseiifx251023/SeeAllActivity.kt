package com.example.roomdatabaseiifx251023

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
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

class SeeAllActivity : ComponentActivity() {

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
                        SeeAllDestinations()
                    }
                }
            }
        }
    }
//}


@Composable
fun SeeAllDestinations(
    modifier: Modifier = Modifier,
    viewModel: TravelDestinationViewModel = viewModel(
        factory = TravelDestinationViewModelFactory(
            AppDatabase.getDatabase(LocalContext.current).travelDestinationDao()
        )
    )
) {
    //  val scope = rememberCoroutineScope()

    // var travelDestinations by remember { mutableStateOf(listOf<TravelDestination>()) }
   // var name by remember { mutableStateOf("") }
    //var country by remember { mutableStateOf("") }
    //var visited: Boolean by remember { mutableStateOf(false) }
    val destinations by viewModel.allDestinations.collectAsState(initial = emptyList())
    val context = LocalContext.current

    Column (
        Modifier.fillMaxWidth().absolutePadding(10.dp, 100.dp, 10.dp, 0.dp), horizontalAlignment = Alignment.CenterHorizontally)
    {
      //  Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            intentMainActivitya(context)
        }) {
            Text("Return to main activity")
        }


        Spacer(modifier = Modifier.height(20.dp))

        Spacer(modifier = Modifier.height(20.dp))


        LazyColumn(modifier = modifier) {
            items(destinations) { destination ->
                var locationText = destination.name + ", " + destination.country
                var visitedText = if (destination.visited) "Visited" else "Not Visited"
                Text(text = locationText)
                Text(text = visitedText)
                Text(text = "----------------")

                // You can add buttons here to delete the destination
                // onClick = { viewModel.deleteDestination(destination) }
            }
        }
        //users.forEach { user ->
        //    Text("ID: ${user.id}, Name: ${user.name}, Age: ${user.age}")
        //}
    }

    // Your UI layout goes here, for example:

}

fun intentMainActivitya(context: Context)
{
    val intent: Intent = Intent(
        context,
        MainActivity::class.java
    )
    intent.putExtra("message", "Hello, World!")
    context.startActivity(intent)
}

