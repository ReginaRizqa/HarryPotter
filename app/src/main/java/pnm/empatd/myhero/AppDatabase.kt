package pnm.empatd.myhero

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Character::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun  characterDao(): CharacterDAO

    companion object {

        @Volatile
        var INSTANCE: AppDatabase? = null

        fun getInstance(applicationContext: Context): AppDatabase {
            return INSTANCE ?: Room.databaseBuilder(
                applicationContext,
                klass = AppDatabase::class.java, "database-potter"
            ).build().also {
                INSTANCE = it
            }
        }


    }


}