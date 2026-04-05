package pnm.empatd.myhero

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitAPI {

    val retrofit = Retrofit.Builder()
        .baseUrl("https://indonesia-public-static-api.vercel.app/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val service: HeroService = retrofit.create<HeroService>(HeroService::class.java)


    val retrofitPotter = Retrofit.Builder()
        .baseUrl("https://potterapi-fedeperin.vercel.app/") // menentukan alamat dasar server
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val potterService: PotterService = retrofitPotter.create<PotterService>(PotterService::class.java) // menghubungkan konfigurasi Retrofit

}

// penyedia koneksi ke server (API)