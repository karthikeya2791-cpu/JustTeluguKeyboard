package com.karthikeya.justtelugukeyboard

import android.graphics.Color
import android.inputmethodservice.InputMethodService
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView

class TeluguInputMethodService : InputMethodService() {

    private val teluguKeys = listOf(
        "అ", "ఆ", "ఇ", "ఈ", "ఉ", "ఊ", "ఋ", "ఎ", "ఏ", "ఐ", "ఒ", "ఓ", "ఔ",
        "క", "ఖ", "గ", "ఘ", "చ", "ఛ", "జ", "ఝ", "ట", "ఠ", "డ", "ఢ", "ణ",
        "త", "థ", "ద", "ధ", "న", "ప", "ఫ", "బ", "భ", "మ", "య", "ర", "ల",
        "వ", "శ", "ష", "స", "హ", "ళ", "క్ష", "ఱ", "ా", "ి", "ీ", "ు", "ూ",
        "ృ", "ె", "ే", "ై", "ొ", "ో", "ౌ", "ం", "ః", "్"
    )

    override fun onCreateInputView(): View {
        val container = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(Color.parseColor("#ECEFF1"))
            setPadding(8, 8, 8, 8)
        }

        val scrollView = ScrollView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                520
            )
        }

        val gridLayout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        val rowSize = 7
        var index = 0
        while (index < teluguKeys.size) {
            val rowLayout = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }

            for (col in 0 until rowSize) {
                if (index >= teluguKeys.size) break
                val ch = teluguKeys[index++]
                val btn = Button(this).apply {
                    text = ch
                    textSize = 18f
                    setTextColor(Color.BLACK)
                    setBackgroundColor(Color.WHITE)
                    val params = LinearLayout.LayoutParams(0, 110, 1f).apply {
                        setMargins(4, 4, 4, 4)
                    }
                    layoutParams = params
                    setOnClickListener {
                        currentInputConnection?.commitText(ch, 1)
                    }
                }
                rowLayout.addView(btn)
            }
            gridLayout.addView(rowLayout)
        }

        scrollView.addView(gridLayout)
        container.addView(scrollView)

        val actionRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, 6, 0, 0)
        }

        val spaceBtn = Button(this).apply {
            text = "Space"
            layoutParams = LinearLayout.LayoutParams(0, 110, 2f).apply {
                setMargins(4, 4, 4, 4)
            }
            setOnClickListener {
                currentInputConnection?.commitText(" ", 1)
            }
        }

        val backBtn = Button(this).apply {
            text = "⌫"
            layoutParams = LinearLayout.LayoutParams(0, 110, 1f).apply {
                setMargins(4, 4, 4, 4)
            }
            setOnClickListener {
                currentInputConnection?.deleteSurroundingText(1, 0)
            }
        }

        val enterBtn = Button(this).apply {
            text = "Enter"
            layoutParams = LinearLayout.LayoutParams(0, 110, 1f).apply {
                setMargins(4, 4, 4, 4)
            }
            setOnClickListener {
                currentInputConnection?.commitText("\n", 1)
            }
        }

        actionRow.addView(spaceBtn)
        actionRow.addView(backBtn)
        actionRow.addView(enterBtn)
        container.addView(actionRow)

        return container
    }
}
