package pnm.empatd.myhero

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide

class DetailActivity : AppCompatActivity() { // Mendeklarasikan kelas aktivitas
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail) // menghubungkan dgn desain tampilan
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom) // memberikan jarak (padding) pada tampilan
            insets
        }
        val imageViewProfile = findViewById<ImageView>(R.id.imageProfile) // Mencari komponen gambar (ImageView) di dalam XML, berdasarkan ID
        val textViewName = findViewById<TextView>(R.id.textViewName)

        textViewName.text = "Harry Potter"

        val url = "https://raw.githubusercontent.com/fedeperin/potterapi/main/public/images/characters/harry_potter.png" // variabel string berisi alamat (URL) gambar karakter.

        Glide.with(imageViewProfile)  // proses pemuatan gambar
            .load(url)                // mengambil data gambar
            .into(imageViewProfile)    // memasang gambar ke dalam komponen imageViewProfil
    }

}