package pnm.empatd.myhero

import org.intellij.lang.annotations.Language
import retrofit2.http.GET
import retrofit2.http.Path

interface PotterService {

    @GET("/{lang}/characters")
    suspend fun getCharacters(@Path("lang")language: String="en"): List<Character> // mengganti teks {lang} di URL menjadi bahasa yang diinginkan
}

// daftar perintah atau rute apa saja yang tersedia di API.