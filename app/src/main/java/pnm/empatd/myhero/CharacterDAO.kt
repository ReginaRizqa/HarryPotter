package pnm.empatd.myhero

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CharacterDAO {

    @Query("Select * from characters")
    suspend fun  getAllCharacters(): List<Character>

    @Insert
    suspend fun  insert(vararg character: Character)
}