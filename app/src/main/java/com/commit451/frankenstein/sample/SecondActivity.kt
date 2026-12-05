package com.commit451.frankenstein.sample

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

import java.util.concurrent.TimeUnit

class SecondActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        val textUsername = findViewById<TextView>(R.id.textUsername)
        val buttonCrash = findViewById<Button>(R.id.buttonCrash)
        val buttonCrashDelayed = findViewById<Button>(R.id.buttonCrashDelayed)

        textUsername.text = UserManager.username()
        buttonCrash.setOnClickListener { throw IllegalArgumentException("blah") }
        buttonCrashDelayed.setOnClickListener { v -> v.postDelayed({ throw IllegalStateException("Blah") }, TimeUnit.SECONDS.toMillis(3)) }
    }
}
