package com.example.appandroid

import android.os.Bundle
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val imagePokemon = findViewById<ImageView>(R.id.imageView)
        val btn = findViewById<Button>(R.id.button)

        Glide
            .with(this)
            .load("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/1010.png")
            .into(imagePokemon)

        btn.setOnClickListener{
            val number = (1..1010).random()
            getPhotoRandom(number = number, image = imagePokemon)
        }
    }

    private fun getPhotoRandom(number: Int, image: ImageView){
        Glide
            .with(this)
            .load("https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/${number}.png")
            .into(image)
    }

}