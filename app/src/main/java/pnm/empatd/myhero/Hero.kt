package pnm.empatd.myhero

import android.accessibilityservice.GestureDescription
import com.google.gson.annotations.SerializedName
import java.time.Year


data class Hero(
    val name: String,
    @SerializedName("birth_year")
    val birthYear: Any,
    @SerializedName("death_year")
    val deathYear: Integer,
    val description: String,
    @SerializedName("asceesion_year")
    val asceesionYear: Int,
)