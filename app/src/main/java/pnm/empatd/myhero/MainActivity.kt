package pnm.empatd.myhero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import pnm.empatd.myhero.ui.theme.MyHeroTheme
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val db = AppDatabase.getInstance(applicationContext)
        setContent {
            MyHeroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }


        RetrofitAPI.service.getHeroes().enqueue(object: Callback<List<Hero>>{

            //Is Succes
            override fun onResponse(
                call: Call<List<Hero>?>,
                response: Response<List<Hero>?>
            ) {
                val myHeroes = response.body()!!

                for (hero in myHeroes) {
                    println(hero.name)
                }
            }

            //Failed
            override fun onFailure(
                call: Call<List<Hero>?>,
                t: Throwable
            ) {
                println("Error ${t.message}")
            }
        })
        println("Selesai")

    }
}

//        lifecycleScape.Launch {
//
//            val myHeroes = RetrofitAPI.service.getHeroesByName("")
//            for (hero in myHeroes){
//                println(hero.name)
//            }
//            println("Selesai")
//        }
//        println("Selesai")

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MyHeroTheme {
        Greeting("Android")
    }
}

