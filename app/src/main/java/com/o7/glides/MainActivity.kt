package com.o7.glides

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.o7.glides.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    val ImageURL="https://thumbs.dreamstime.com/b/beautiful-rain-forest-ang-ka-nature-trail-doi-inthanon-national-park-thailand-36703721.jpg"
//    private lateinit var binding: ActivityMainBinding
//    var btn: Button?=null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
//        binding= ActivityMainBinding.inflate(layoutInflater)
        setContentView(R.layout.activity_main)
        val IV = findViewById<ImageView>(R.id.glideImgView)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    Glide.with(this)
        .load(ImageURL)
//        .error(R.drawable.ic_launcher_background)
//        .centerCrop()
        .circleCrop()
        .into(IV)



    }
}