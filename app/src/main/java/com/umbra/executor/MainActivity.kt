
package com.umbra.executor

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {

    private val background = Color.rgb(12, 12, 15)
    private val panel = Color.rgb(23, 23, 28)
    private val gold = Color.rgb(190, 155, 90)
    private lateinit var editor: EditText
    private lateinit var console: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = background
        window.navigationBarColor = background

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 12)
            setBackgroundColor(background)
        }

        val header = TextView(this).apply {
            text = "UMBRA"
            textSize = 27f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
        }

        val subtitle = TextView(this).apply {
            text = "ANDROID SCRIPT ENVIRONMENT"
            textSize = 10f
            setTextColor(Color.GRAY)
        }

        editor = EditText(this).apply {
            hint = "-- Write Luau code here"
            setHintTextColor(Color.DKGRAY)
            setTextColor(Color.LTGRAY)
            textSize = 14f
            gravity = Gravity.TOP or Gravity.START
            typeface = Typeface.MONOSPACE
            setPadding(14, 14, 14, 14)
            setBackgroundColor(panel)
            minLines = 12
            maxLines = 20
        }

        val execute = Button(this).apply {
            text = "EXECUTE PREVIEW"
            setTextColor(gold)
            setBackgroundColor(panel)
            setOnClickListener {
                console.text =
                    "UMBRA: Local preview only.\n" +
                    "Roblox execution is not connected."
            }
        }

        val clear = Button(this).apply {
            text = "CLEAR"
            setTextColor(Color.LTGRAY)
            setBackgroundColor(panel)
            setOnClickListener {
                editor.text.clear()
                console.text = "Console cleared."
            }
        }

        val consoleTitle = TextView(this).apply {
            text = "CONSOLE"
            textSize = 13f
            setTextColor(gold)
            typeface = Typeface.DEFAULT_BOLD
        }

        console = TextView(this).apply {
            text = "UMBRA initialized.\nWaiting for input..."
            textSize = 12f
            setTextColor(Color.LTGRAY)
            setPadding(12, 12, 12, 12)
            setBackgroundColor(panel)
        }

        root.addView(header)
        root.addView(subtitle)

        root.addView(space(22))
        root.addView(editor, LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f
        ))

        val buttons = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        buttons.addView(execute, LinearLayout.LayoutParams(
            0, ViewGroup.LayoutParams.WRAP_CONTENT, 2f
        ))

        buttons.addView(clear, LinearLayout.LayoutParams(
            0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f
        ))

        root.addView(buttons)
        root.addView(consoleTitle)
        root.addView(console)

        setContentView(root)
    }

    private fun space(height: Int): android.view.View {
        return android.view.View(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1, height
            )
        }
    }
}
