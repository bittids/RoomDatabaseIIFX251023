package com.example.roomdatabaseiifx251023

//import kotlinx.coroutines.delay
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdatabaseiifx251023.ui.theme.RoomDatabaseIIFX251023Theme


//private val Flow<TravelDestination>.name: String

class UpdateActivity : ComponentActivity() {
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
                    TravelDestinationUpdate()
                }
            }
        }
    }
}

@Composable
fun TravelDestinationUpdate(
    modifier: Modifier = Modifier,
    viewModel: TravelDestinationViewModel = viewModel(
        factory = TravelDestinationViewModelFactory(
            AppDatabase.getDatabase(LocalContext.current).travelDestinationDao()
        )
    )
) {
    //  val scope = rememberCoroutineScope()

    //var travelDestinations by remember { mutableStateOf(listOf<TravelDestination>()) }
    var travelDestination by remember { mutableStateOf(TravelDestination()) }
  //  var travelDestination: TravelDestination? = null
  //  val varRepoSingleton = VarRepoSingleton.getInstance()
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var visited: Boolean by remember { mutableStateOf(false) }
    val destinations by viewModel.allDestinations.collectAsState(initial = emptyList())
    //  val radioOptions = listOf("Calls", "Missed", "Friends")
    //  val (selectedOption, onOptionSelected) = remember { mutableStateOf(1) }
    //  val options = listOf("Option 1", "Option 2", "Option 3")
    val options = destinations
    var intOptionIDSelected by remember { mutableIntStateOf(0) }
    val (selectedOption, onOptionSelected) = remember { mutableIntStateOf(0) }
    val context = LocalContext.current

    Column (
        Modifier
            .fillMaxWidth()
            .absolutePadding(10.dp, 100.dp, 10.dp, 0.dp), horizontalAlignment = Alignment.CenterHorizontally)
    {
        Spacer(modifier = Modifier.height(20.dp))
        /*
          TextField(value = name, onValueChange = { name = it }, label = { Text("Destination") })
           TextField(value = country, onValueChange = { country = it }, label = { Text("Country") })
           Text("check here if located has been visited")
           Checkbox(
               checked = visited,
               onCheckedChange = { visited = it }
           )
        Button(onClick = {

            var destination = TravelDestination(name = name, country = country, visited = visited)
            viewModel.deleteOneDestination(selectedOption)
            name = ""
            country = ""
            visited = false
        }) {
            Text("Update Destination")
        }
        //     Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            intentMainActivityx(context)
        }) {
            Text("Back to main activity")
        }

        Spacer(modifier = Modifier.height(20.dp))
*/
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
        Spacer(modifier = Modifier.height(20.dp))
        // the next column is from
        // https://www.bing.com/search?q=android%20studio%20radio%20buttons%20sample%20code%20%2B%20id%20compose&qs=n&form=QBRE&sp=-1&ghc=1&lq=0&pq=android%20studio%20radio%20buttons%20sample%20code%20%2B%20id%20compose&sc=12-53&sk=&cvid=D46600FC69EF4DF9950544C9699A83B6
        // or a bing search for android studio radio buttons sample code + id compose
        Column(Modifier.selectableGroup()) {
            options.forEach { option ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .selectable(
                            selected = (option.id == selectedOption),
                            //   selected = (option.id == 0),

                            // android requires that queries happen in a separate thread
                            // the query below is from the copilot answer to
                            // https://www.bing.com/search?q=android+compose+jetpack+room+database+query+return+value+thread+safe&form=QBLH&sp=-1&ghc=1&lq=0&pq=android+compose+jetpack+room+database+query+return+value+thread+safe&sc=7-68&qs=n&sk=&cvid=C1D33DB336194626A2D4FEF621C3790B
                            onClick = {
                                onOptionSelected(option.id)
                                intOptionIDSelected = option.id
                             //   val travelDestinationx = viewModel.getOneDestination(option.id)
                            //    name = viewModel.name
                            //    country = travelDestination.country
                            //    visited = travelDestination.visited

                            },
                            role = Role.RadioButton
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    RadioButton(
                        selected = (option.id == selectedOption),
                        onClick = null // Accessibility best practice
                    )

                    Text(
                        text = option.name + " " + option.country,
                        Modifier.padding(start = 16.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Button(onClick = {
                intentUpdateFormActivity(context, intOptionIDSelected)
            }) {
                Text("Send choice to update")
            }

            Button(onClick = {
                intentMainActivityx(context)
            }) {
                Text("Back to main activity")
            }

        }
    }

    // Your UI layout goes here, for example:

}

fun intentUpdateFormActivity(context: Context, intOptionIDSelected: Int)
{
    val intent: Intent = Intent(
        context,
        UpdateFormThreeActivity::class.java
    )
    intent.putExtra("intOptionIDSelected", intOptionIDSelected)

    // In SecondActivity.java
   // val message: String = getIntent().getStringExtra("message")
    //Log.d("SecondActivity", message) // Outputs: Hello, World!
    context.startActivity(intent)
}

fun intentMainActivityx(context: Context)
{
    val intent: Intent = Intent(
        context,
        MainActivity::class.java
    )
    intent.putExtra("message", "Hello, World!")
    context.startActivity(intent)
}


@Composable
fun Greeting3(name: String, modifier: Modifier = Modifier) {
   // Text(
   //     text = "Hello $name!",
  //      modifier = modifier
  //  )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3() {
    RoomDatabaseIIFX251023Theme {
        Greeting3("Android")
    }
}