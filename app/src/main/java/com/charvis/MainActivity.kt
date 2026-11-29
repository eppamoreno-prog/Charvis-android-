package com.charvis

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.setPadding

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)

        val view = TextView(this).apply {
            text = "CHARVIS\nTu asistente personal"
            textSize = 24f
            setPadding(48)
        }

        setContentView(view)
    }
}
