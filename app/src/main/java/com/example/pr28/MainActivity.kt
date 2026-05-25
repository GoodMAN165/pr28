package com.example.pr28

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnShowDialog).setOnClickListener {
            val dialog = TaskDialogFragment()
            dialog.show(supportFragmentManager, "TaskDialog")
        }
    }
}