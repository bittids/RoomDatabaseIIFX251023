package com.example.roomdatabaseiifx251023

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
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
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.roomdatabaseiifx251023.ui.theme.RoomDatabaseIIFX251023Theme

class UpdateFormThreeActivity : ComponentActivity() {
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
                    UpdateForm(intent = intent)
                }
            }
        }
    }
}


@Composable
fun UpdateForm(
    modifier: Modifier = Modifier,
    viewModel: TravelDestinationViewModel = viewModel(
        factory = TravelDestinationViewModelFactory(
            AppDatabase.getDatabase(LocalContext.current).travelDestinationDao()
        )
    ),
     intent: Intent
) {
    //  val scope = rememberCoroutineScope()

    //var travelDestinations by remember { mutableStateOf(listOf<TravelDestination>()) }
    //  var travelDestination by remember { mutableStateOf(TravelDestination()) }
    //  var travelDestination: TravelDestination? = null
    //  val varRepoSingleton = VarRepoSingleton.getInstance()
    //  var name by remember { mutableStateOf("") }
    //  var country by remember { mutableStateOf("") }
    //  var visited: Boolean by remember { mutableStateOf(false) }
    //   val destinations by viewModel.allDestinations.collectAsState(initial = emptyList())
    // Source - https://stackoverflow.com/a
// Posted by tyg
// Retrieved 2025-11-07, License - CC BY-SA 4.0

    // val selectedDestination by viewModel.selectedDestination.collectAsStateWithLifecycle()
    val selectedDestination by viewModel.selectedDestination.collectAsState(null)
// Source - https://stackoverflow.com/a
// Posted by tyg
// Retrieved 2025-11-07, License - CC BY-SA 4.0

    var name by remember(selectedDestination) { mutableStateOf(selectedDestination?.name ?: "") }
    var country by remember(selectedDestination) {
        mutableStateOf(
            selectedDestination?.country ?: ""
        )
    }
    var visited by remember(selectedDestination) {
        mutableStateOf(
            selectedDestination?.visited ?: ""
        )
    }
    var boolVisited: Boolean by remember { mutableStateOf(false) }

    if (visited == true) {
        boolVisited = true
    } else {
        boolVisited = false
    }

    // val intOptionIDSelected: Int = getIntent().getIntExtra("intOptionIDSelected")
    //  val radioOptions = listOf("Calls", "Missed", "Friends")
    //  val (selectedOption, onOptionSelected) = remember { mutableStateOf(1) }
    //  val options = listOf("Option 1", "Option 2", "Option 3")
    // val options = destinations
    val (selectedOption, onOptionSelected) = remember { mutableIntStateOf(0) }
    val context = LocalContext.current
    //val bundle: Bundle? = intent.extras
    val intOptionIDSelected: Int = intent.getIntExtra("intOptionIDSelected", 0)
    //val intOptionIDSelected = 1
    //val intOptionIDSelected: Int = intent.getIntExtra("intOptionIDSelected")
    // 251107 this code is copied from a lifecycle sample code
    // lifecyclescope causes an error
    // when you clean up code, delete this secion
    //lifecycleScope.launch {
    //      try {
    //        val db = AppDatabase.getDatabase(applicationContext)
    //       val userDao = db.userDao()
    //       userDao.insertUser(User(0, "John", "john@example.com"))
    //   } catch (e: Exception) {
    //       Log.e("DB Error", e.toString())
    //   }
    //}
    //  val intOptionIDSelected: Int = Intent.getExtraInt("intOptionSelected", 0)
    //val  ss:String = intent.getStringExtra("samplename").toString(:String = intent.getStringExtra("samplename").toString():String = intent.getStringExtra("samplename").toString()
    viewModel.selectDestination(intOptionIDSelected)

    //  showToast(context = context, message = "Float data is:")

    Column(
        Modifier
            .fillMaxWidth()
            .absolutePadding(10.dp, 100.dp, 10.dp, 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    )
    {
        Spacer(modifier = Modifier.height(20.dp))
        TextField(value = name, onValueChange = { name = it }, label = { Text("Destination") })
        TextField(value = country, onValueChange = { country = it }, label = { Text("Country") })
        Text("check here if located has been visited")
        Checkbox(
            checked = boolVisited,
            onCheckedChange = { visited = it }
        )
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
        Button(onClick = {
            viewModel.updateOneDestination(
                name,
                country,
                boolVisited,
                intOptionIDSelected
                )
            intentUpdateResultActivity(context, name, country, boolVisited)
        }) {
            Text("Proceed with Update")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {

            intentUpdateResultActivity(context, name, country, boolVisited)
        }) {
            Text("See update results")
        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            intentMainActivityy(context)
        }) {
            Text("Back to main activity")
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}



fun showToast(
  //  applicationContext: Context,
    context: Context,
    message: String,
    duration: Int = Toast.LENGTH_LONG
) {
    if (!message.contains("null"))
        Toast.makeText(context, message, duration).show()
}



fun intentUpdateResultActivity(context: Context,  name: String, country:String, visited:Boolean)
{
    //  context.startActivity(Intent(context, UpdateFormActivity::class.java))
    val intent: Intent = Intent(
        context,
        UpdateResultActivity::class.java)
    //` val destinationData: DestinationData = DestinationData(name, country, visited)
    //intent = ContactsContract.Profile("Nathan", 23, true)

    //intent.putExtra("destinationData", destinationData)
    intent.putExtra("name", name)
    intent.putExtra("country", country)
    intent.putExtra("visited", visited)

    // In SecondActivity.java
    // val message: String = getIntent().getStringExtra("message")
    //Log.d("SecondActivity", message) // Outputs: Hello, World!
    context.startActivity(intent)
}


/*
fun intentUpdateFormActivity(context: Context, intOptionIDSelected: Int)
{
    val intent: Intent = Intent(context, UpdateFormActivity::class.java)
    intent.putExtra("intOptionSelected", intOptionIDSelected)

    // In SecondActivity.java
    // val message: String = getIntent().getStringExtra("message")
    //Log.d("SecondActivity", message) // Outputs: Hello, World!
    context.startActivity(intent)
}

 */

fun intentMainActivityy(context: Context)
{
    val intent: Intent = Intent(context, MainActivity::class.java)
    intent.putExtra("message", "Hello, World!")
    context.startActivity(intent)
}




@Composable
fun GreetingFour(name: String, modifier: Modifier = Modifier) {
    // Text(
    //     text = "Hello $name!",
    //      modifier = modifier
    //  )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4() {
    RoomDatabaseIIFX251023Theme {
        GreetingFour("Android")
    }
}

