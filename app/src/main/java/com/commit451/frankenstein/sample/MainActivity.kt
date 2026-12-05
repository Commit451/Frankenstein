package com.commit451.frankenstein.sample

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textUsername = findViewById<TextView>(R.id.textUsername)
        val buttonCrash = findViewById<Button>(R.id.buttonCrash)
        val buttonCrashDelayed = findViewById<Button>(R.id.buttonCrashDelayed)
        val buttonSecondActivity = findViewById<Button>(R.id.buttonSecondActivity)
        val switchShouldRelaunch = findViewById<SwitchCompat>(R.id.switchShouldRelaunch)

        textUsername.text = UserManager.username()
        buttonCrash.setOnClickListener { throw IllegalArgumentException("blah") }
        buttonCrashDelayed.setOnClickListener { v -> v.postDelayed({ throw IllegalStateException("Blah") }, TimeUnit.SECONDS.toMillis(3)) }
        buttonSecondActivity.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }
        switchShouldRelaunch.isChecked = App.get().shouldRelaunch
        switchShouldRelaunch.setOnCheckedChangeListener { _, isChecked ->
            App.get().shouldRelaunch = isChecked
        }
    }
}
