package com.example.roomdatabaseiifx251023
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


//interface TravelDestinationDao {
//}
@Dao
interface TravelDestinationDao {
    @Query("SELECT * FROM travel_destinations")
    fun getAllDestinations(): Flow<List<TravelDestination>>

    @Query("SELECT * FROM travel_destinations WHERE id = :idx")
    fun getOneDestination(idx: Int): Flow<TravelDestination>

    @Query("SELECT * FROM travel_destinations WHERE id = :idx")
    suspend fun getOneDestinationx(idx: Int): TravelDestination

    @Query("UPDATE travel_destinations SET " +
            "name = :name, " +
            "country = :country, " +
            "visited = :visited " +
            "WHERE id =:id"
    )

    suspend fun updateOne(
        name: String?,
        country: String?,
        visited: Boolean?,
        id: Int
    )



    @Insert
    suspend fun insert(destination: TravelDestination)

    @Delete
    suspend fun delete(destination: TravelDestination)

    @Query("DELETE FROM travel_destinations WHERE id = :idx")
    suspend fun deleteOne(idx: Int)

    @Query("DELETE FROM travel_destinations")
    suspend fun deleteAll()

}