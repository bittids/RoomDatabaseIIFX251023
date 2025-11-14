package com.example.roomdatabaseiifx251023

//data class TravelDestination()
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "travel_destinations")
data class TravelDestination(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String = "defaultName",
    val country: String = "defaultCountry" ,
    val visited: Boolean = false
)
