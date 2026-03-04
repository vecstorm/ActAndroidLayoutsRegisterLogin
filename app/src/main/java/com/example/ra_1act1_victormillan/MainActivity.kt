package com.example.ra_1act1_victormillan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val changeActivityButton = findViewById<Button>(R.id.BotonPrimeraPag)

        changeActivityButton.setOnClickListener{
            val changeActivityIntent = Intent(this, SecondActivity::class.java)
            startActivity(changeActivityIntent)
        }
    }
}