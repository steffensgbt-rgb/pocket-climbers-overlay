package de.pocketclimbers.overlay

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var startButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(40, 40, 40, 40)
            setBackgroundColor(Color.WHITE)
        }

        val title = TextView(this).apply {
            text = "Pocket Climbers"
            textSize = 30f
            setTextColor(Color.BLACK)
            gravity = Gravity.CENTER
        }

        statusText = TextView(this).apply {
            text = "Willkommen bei Pocket Climbers!"
            textSize = 16f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }

        startButton = Button(this).apply {
            text = "Overlay starten"
            textSize = 18f
            setOnClickListener {
                startOverlay()
            }
        }

        layout.addView(
            title,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        layout.addView(
            statusText,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                topMargin = 30
                bottomMargin = 30
            }
        )

        layout.addView(
            startButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )

        setContentView(layout)
    }

    private fun startOverlay() {

        if (!Settings.canDrawOverlays(this)) {

            statusText.text =
                "Bitte erlaube Pocket Climbers die Anzeige über anderen Apps."

            val intent = Intent(
                Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:$packageName")
            )

            startActivity(intent)
            return
        }

        try {
            startService(
                Intent(this, ClimberOverlayService::class.java)
            )

            statusText.text = "Pocket Climbers Overlay gestartet!"
            startButton.text = "Overlay läuft"

        } catch (e: Exception) {

            statusText.text =
                "Fehler beim Starten: ${e.message}"

        }
    }

    override fun onResume() {
        super.onResume()

        if (::statusText.isInitialized &&
            Settings.canDrawOverlays(this)
        ) {
            statusText.text =
                "Overlay-Berechtigung erteilt. Du kannst starten."
        }
    }
}
