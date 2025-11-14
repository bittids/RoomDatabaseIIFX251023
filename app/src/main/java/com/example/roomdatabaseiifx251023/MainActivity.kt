package com.example.roomdatabaseiifx251023

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.roomdatabaseiifx251023.ui.theme.RoomDatabaseIIFX251023Theme
//import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
//
// import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel

import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.TextField
//import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
//import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

// this project derives code from
// https://kotlinlang.org/docs/ksp-quickstart.html#add-a-processor
// https://iifx.dev/en/articles/457770601

// it does not use the following line
// https://www.bing.com/search?q=android+kotlin+jetpack+room+database+ksp++sample+code&form=QBLH&sp=-1&ghc=1&lq=0&pq=android+kotlin+jetpack+room+database+ksp++sample+code&sc=10-53&qs=n&sk=&cvid=5121350426424970917534FC917E4366
// and the KSP code is from
// https://developer.android.com/build/migrate-to-ksp
// the lifecycle code is from
// https://developer.android.com/jetpack/androidx/releases/lifecycle
// the lazy column errors were fixed at
// https://developer.android.com/develop/ui/compose/lists#lazy
// intent info available at
//https://www.geeksforgeeks.org/kotlin/start-a-new-activity-using-intent-in-android-using-jetpack-compose/

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RoomDatabaseIIFX251023Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                    TravelDestinationScreen()
                }
            }
        }
    }
}

/*
// var travelDestinations by remember { mutableStateOf(listOf<TravelDestination>()) }
var name by remember { mutableStateOf("") }
var country by remember { mutableStateOf("") }
var visited: Boolean by remember { mutableStateOf(false) }
val destinations by viewModel.allDestinations.collectAsState(initial = emptyList())

Column (
Modifier.fillMaxWidth().absolutePadding(10.dp, 100.dp, 10.dp, 0.dp), horizontalAlignment = Alignment.CenterHorizontally)
{
    Spacer(modifier = Modifier.height(20.dp))
    TextField(value = name, onValueChange = { name = it }, label = { Text("Destination") })
    TextField(value = country, onValueChange = { country = it }, label = { Text("Country") })
    Checkbox(
        checked = visited,
        onCheckedChange = { visited = it }
    )
    Button(onClick = {
        // scope.launch {
        //     userDao.insertUser(User(name = name, age = age.toInt()))
        //     users = userDao.getAllUsers()
        // }
        var destination = TravelDestination(name = name, country = country, visited = visited)
        viewModel.addDestination(destination)
        name = ""
        country = ""
        visited = false
    }) {
        Text("Add Destination")
    }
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



 */


@Composable
fun TravelDestinationScreen(
    modifier: Modifier = Modifier,
    viewModel: TravelDestinationViewModel = viewModel(
        factory = TravelDestinationViewModelFactory(
            AppDatabase.getDatabase(LocalContext.current).travelDestinationDao()
        )
    )
) {
    //  val scope = rememberCoroutineScope()

    // var travelDestinations by remember { mutableStateOf(listOf<TravelDestination>()) }
    var name by remember { mutableStateOf("") }
    var country by remember { mutableStateOf("") }
    var visited: Boolean by remember { mutableStateOf(false) }
    val destinations by viewModel.allDestinations.collectAsState(initial = emptyList())
    val context = LocalContext.current

    Column (
        Modifier.fillMaxWidth().absolutePadding(10.dp, 100.dp, 10.dp, 0.dp), horizontalAlignment = Alignment.CenterHorizontally)
    {
        Spacer(modifier = Modifier.height(20.dp))
        TextField(value = name, onValueChange = { name = it }, label = { Text("Destination") })
        TextField(value = country, onValueChange = { country = it }, label = { Text("Country") })
        Text("check here if located has been visited")
        Checkbox(
            checked = visited,
            onCheckedChange = { visited = it }
        )
        Button(onClick = {
         //   // scope.launch {
         //   //     userDao.insertUser(User(name = name, age = age.toInt()))
         //   //     users = userDao.getAllUsers()
        //    // }
            var destination = TravelDestination(name = name, country = country, visited = visited)
            viewModel.addDestination(destination)
            name = ""
            country = ""
            visited = false
        }) {
            Text("Add Destination without new activity")
        }

        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            intentAddDestinationActivity(context)
        }) {
            Text("Add Destination activity")
        }


        Spacer(modifier = Modifier.height(20.dp))
         Button(onClick = {
            intentDeleteActivity(context)
        }) {
            Text("Delete Destination")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            intentUpdateActivity(context)
        }) {
            Text("Update Destination")
        }
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = {
            intentSeeAllActivity(context)
        }) {
            Text("See All Destinations")
        }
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

fun intentDeleteActivity(context: Context)
{
    val intent: Intent = Intent(
        context,
        DeleteActivity::class.java
    )
    context.startActivity(intent)


}
fun intentSeeAllActivity(context: Context)
{
    val intent: Intent = Intent(
        context,
        SeeAllActivity::class.java
    )
    context.startActivity(intent)


}

fun intentAddDestinationActivity(context: Context)
{
    val intent: Intent = Intent(
        context,
        AddDestination::class.java
    )
    context.startActivity(intent)
}

// 251109 - apperantly, kotlin will not pass by reference,
// //and will not chagne the value
//fun ClearForm(name: String, country:String, visited:Boolean)
//{
//    name = ""
//    country = ""
//    visited = false
//}

fun intentUpdateActivity(context: Context)
{
    context.startActivity(Intent(context, UpdateActivity::class.java))
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
 //   Text(
      //  text = "Hello $name!",
    //    modifier = modifier
 //   )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RoomDatabaseIIFX251023Theme {
        Greeting("Android")
    }
}