package com.example.roomdatabaseiifx251023

//class TravelDestinationViewModel {
//}

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TravelDestinationViewModel(private val destinationDao: TravelDestinationDao) : ViewModel() {
    val allDestinations: Flow<List<TravelDestination>> = destinationDao.getAllDestinations()
    // Source - https://stackoverflow.com/a
// Posted by tyg
// Retrieved 2025-11-07, License - CC BY-SA 4.0

    private val _selectedDestination = MutableStateFlow<TravelDestination?>(null)
// Source - https://stackoverflow.com/a
// Posted by tyg
// Retrieved 2025-11-07, License - CC BY-SA 4.0

    val selectedDestination: StateFlow<TravelDestination?> = _selectedDestination.asStateFlow()

 //   var name: String = "defaultName"
 //   var country: String = "defaultCountry"
 //   var visited: Boolean = false


    fun addDestination(destination: TravelDestination) {
        viewModelScope.launch {
            destinationDao.insert(destination)
        }
    }

    fun deleteOneDestination(destinationId: Int) {
        viewModelScope.launch {
            destinationDao.deleteOne(destinationId)
        }
    }

    fun updateOneDestination(name:String, country:String, visited:Boolean, destinationId: Int) {
        viewModelScope.launch {
            destinationDao.updateOne(name, country, visited, destinationId)
        }
    }

   // fun getOneDestination(destinationId: Int): Flow<TravelDestination> {
    //        val destination: Flow<TravelDestination> = destinationDao.getOneDestination(destinationId)
    //        name
    //        return destination
   // }

    fun getOneDestinationx(destinationId: Int): TravelDestination {
        var destinationx: TravelDestination = TravelDestination(0, "update initial", "", false)
        viewModelScope.launch {
            val destination: TravelDestination = destinationDao.getOneDestinationx(destinationId)
            destinationx = destination
        }
          return destinationx
    }

    // 251107 this function is replaced by the selectDestination function
    // below, as described in the following
// in the snswer to my question
    //https://stackoverflow.com/questions/79807446/how-can-i-return-a-result-from-a-room-database-in-a-thread-safe-way/79811191#79811191
    suspend fun getOneDestinationSuspend(destinationId: Int): TravelDestination {

            val destination: TravelDestination = destinationDao.getOneDestinationx(destinationId)
         //   destinationx = destination
            return destination


            // return@launch destinationDao.getOneDestination(destinationId)
   //     }
   //     return destinationx
//}
    }

    // Source - https://stackoverflow.com/a
// Posted by tyg
// Retrieved 2025-11-07, License - CC BY-SA 4.0

// this code is from one of the answers to my question
    //https://stackoverflow.com/questions/79807446/how-can-i-return-a-result-from-a-room-database-in-a-thread-safe-way/79811191#79811191
    fun selectDestination(destinationId: Int) {
        viewModelScope.launch {
            _selectedDestination.value = destinationDao.getOneDestinationx(destinationId)
        }
    }



    //   private fun TravelDestination.postValue(destination: TravelDestination) {}
}



class TravelDestinationViewModelFactory(private val dao: TravelDestinationDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TravelDestinationViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return TravelDestinationViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}