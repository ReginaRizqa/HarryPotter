package pnm.empatd.myhero

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.room.Room
import coil3.compose.AsyncImage
import pnm.empatd.myhero.ui.theme.MyHeroTheme

class PotterActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val db = AppDatabase.getInstance(applicationContext)

//        val userDao = db.characterDao()
//        val users: List<Character> = userDao.getAllCharacters()

        setContent {
            val characters = remember { mutableStateListOf<Character>() }

            LaunchedEffect(Unit) {
                try {  //jika berhasil maka akan di jalankan di try ini
                    val response = db.characterDao().getAllCharacters().ifEmpty {
                        val temp = RetrofitAPI.potterService.getCharacters()
                        db.characterDao().insert(*temp.toTypedArray())
                        temp
                    }
                    characters.clear()
                    characters.addAll(response)

                    for (character in characters) {
                        println(character.fullName)
                    }
                    println("Selesai")
                }
                catch(e: Exception){              //jika error akan di jalankan di catch ini
                    println("Error: ${e.message}")
                }
                println("Selesai")
            }

            MyHeroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CharacterListScreen( // fungsi tampilan daftar, memberikan data karakter yang sudah diunduh
                        characters = characters,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun CharacterListScreen(characters: List<Character>, modifier: Modifier = Modifier) { // fungsi scrolling
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(characters) { character ->
            CharacterItem(character)
        }
    }
}

@Composable
fun CharacterItem(character: Character) { // fungsi mendesain baris/item
    Box(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) { // menyamping
            AsyncImage(  // Komponen untuk mengunduh gambar dari url
                modifier = Modifier
                    .size(80.dp)
                    .padding(end = 16.dp),
                model = character.image,
                contentDescription = "Photos of ${character.fullName}"
            )

            Column { //menyusun teks scr vertikal
                Text(text = character.fullName ?: "Unknown")
                Text(text = character.hogwartsHouse ?: "Unknown")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CharacterListScreenPreview() {
    MyHeroTheme {
        CharacterListScreen(characters = emptyList())
    }
}