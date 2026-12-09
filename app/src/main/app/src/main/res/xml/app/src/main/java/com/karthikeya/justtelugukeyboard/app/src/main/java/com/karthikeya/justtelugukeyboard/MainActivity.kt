package com.karthikeya.justtelugukeyboard

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }

        val titleText = TextView(this).apply {
            text = "Just Telugu Keyboard"
            textSize = 24f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 24)
        }

        val infoText = TextView(this).apply {
            text = "కీబోర్డ్ ఉపయోగించడానికి ముందు కింది బటన్ ద్వారా Settings లో Enable చేసి, తర్వాత Input Method లో ఎంచుకోండి."
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(0, 0, 0, 36)
        }

        val enableBtn = Button(this).apply {
            text = "Open Keyboard Settings"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS))
            }
        }

        val pickerBtn = Button(this).apply {
            text = "Select Input Method"
            setOnClickListener {
                val imm = getSystemService(INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
                imm.showInputMethodPicker()
            }
        }

        layout.addView(titleText)
        layout.addView(infoText)
        layout.addView(enableBtn)
        layout.addView(pickerBtn)

        setContentView(layout)
    }
}
