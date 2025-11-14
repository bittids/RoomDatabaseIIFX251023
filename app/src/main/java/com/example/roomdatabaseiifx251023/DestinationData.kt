package com.example.roomdatabaseiifx251023

import kotlinx.serialization.Serializable

// the data class and serializable info is at
//https://sebhastian.com/android-putextra/#:~:text=In%20the%20SecondActivity%20class%2C%20you%20can%20retrieve%20the,World%21%20string%20saved%20under%20the%20message%20name%20identifier.
@Serializable
data class DestinationData(
val name: String,
val country: String,
val visited: Boolean

)
