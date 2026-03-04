package com.example.ra_1act1_victormillan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class SecondActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.second_activity)

        val changeActivityButton = findViewById<Button>(R.id.GoToActivitythree)

        changeActivityButton.setOnClickListener{
            val changeActivityIntent = Intent(this, ActivityThree::class.java)
            startActivity(changeActivityIntent)
        }
    }
}