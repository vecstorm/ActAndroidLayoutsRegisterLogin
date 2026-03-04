package com.example.ra_1act1_victormillan

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.util.Log
import android.widget.Toast

class ActivityThree: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_thee)
        val TAG = "hola"

        val changeActivityButton = findViewById<Button>(R.id.buttonBackToMainMenu)
        val goToLogCat = findViewById<Button>(R.id.LogCatButton)
        val goToToast = findViewById<Button>(R.id.ToastButton)

        changeActivityButton.setOnClickListener{
            val changeActivityIntent = Intent(this, MainActivity::class.java)
            startActivity(changeActivityIntent)
        }

        goToLogCat.setOnClickListener{
            Log.i(TAG, "boto apretat Logcat")
        }

        goToToast.setOnClickListener{
            Toast.makeText(this, "Boto apretat Toast", Toast.LENGTH_SHORT).show()
        }
    }
}