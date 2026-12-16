package com.getmodshafiq.demo

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val bg = Color.rgb(3, 18, 8)
    private val panel = Color.rgb(10, 39, 19)
    private val green = Color.rgb(0, 255, 100)
    private val pink = Color.rgb(255, 65, 185)
    private val blue = Color.rgb(56, 189, 248)
    private lateinit var content: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun page(title: String, subtitle: String) {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(bg)
            isFillViewport = true
        }
        content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 30, 22, 28)
        }
        scroll.addView(content)
        setContentView(scroll)

        val brand = text("GET MOD SHAFIQ", 14f, green, true)
        content.addView(brand)
        content.addView(space(18))
        content.addView(text(title, 28f, Color.WHITE, true))
        content.addView(space(6))
        content.addView(text(subtitle, 14f, blue, false))
        content.addView(space(24))
    }

    private fun showHome() {
        page("COMMAND CENTER", "HACKED BY GETMODSHAFIQ 🚭")
        card("SYSTEM STATUS", "ONLINE  •  DEMO BUILD  •  VERSION 1.0")
        content.addView(space(16))
        content.addView(text("QUICK ACCESS", 13f, pink, true))
        content.addView(space(10))
        actionButton("Dashboard") { showHome() }
        actionButton("Developer Tools") { showTools() }
        actionButton("Settings") { showSettings() }
        actionButton("About") { showAbout() }
        content.addView(space(24))
        content.addView(text("This is a starter demo app for Android testing.", 13f, Color.LTGRAY, false))
    }

    private fun showTools() {
        page("DEVELOPER TOOLS", "Choose a demo action")
        actionButton("Code Generator") { toast("Code Generator demo selected") }
        actionButton("Bug Analyzer") { toast("Bug Analyzer demo selected") }
        actionButton("UI Architect") { toast("UI Architect demo selected") }
        actionButton("Back to Home") { showHome() }
    }

    private fun showSettings() {
        page("SETTINGS", "Demo application preferences")
        card("APP THEME", "Dark green hacker theme")
        actionButton("Show app information") { showAbout() }
        actionButton("Back to Home") { showHome() }
    }

    private fun showAbout() {
        page("ABOUT", "GET MOD SHAFIQ")
        card("VERSION", "1.0.0  •  Android Kotlin Demo")
        card("PACKAGE", "com.getmodshafiq.demo")
        card("PURPOSE", "A simple installable demo project for testing.")
        actionButton("Back to Home") { showHome() }
    }

    private fun card(heading: String, body: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 16)
            background = rounded(panel, pink, 18)
        }
        box.addView(text(heading, 12f, green, true))
        box.addView(space(8))
        box.addView(text(body, 14f, Color.WHITE, false))
        content.addView(box, LinearLayout.LayoutParams(-1, -2))
    }

    private fun actionButton(label: String, action: () -> Unit) {
        val button = Button(this).apply {
            text = label
            textSize = 14f
            isAllCaps = false
            setTextColor(Color.WHITE)
            background = rounded(Color.rgb(15, 55, 27), green, 14)
            setOnClickListener { action() }
        }
        val lp = LinearLayout.LayoutParams(-1, 54)
        lp.bottomMargin = 10
        content.addView(button, lp)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean) =
        TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    private fun space(height: Int) = View(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, height)
    }

    private fun rounded(color: Int, stroke: Int, radius: Int) =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(2, stroke)
        }

    private fun toast(message: String) =
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
}
