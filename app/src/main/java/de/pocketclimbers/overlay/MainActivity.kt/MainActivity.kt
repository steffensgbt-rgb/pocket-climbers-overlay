
package de.pocketclimbers.overlay

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 40, 32, 40)
        }

        layout.addView(TextView(this).apply {
            text = "POCKET CLIMBERS 0.5\n\nDein Pixel-Bewohner wartet!"
            textSize = 22f
            gravity = Gravity.CENTER
        })

        layout.addView(Button(this).apply {
            text = "1. Overlay erlauben"
            setOnClickListener {
                val intent = Intent(
                    Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:$packageName")
                )
                startActivity(intent)
            }
        })

        layout.addView(Button(this).apply {
            text = "2. Bewohner anzeigen"
            setOnClickListener {
                if (Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(
                        this@MainActivity,
                        ClimberOverlayService::class.java
                    )
                    if (Build.VERSION.SDK_INT >= 26) {
                        startForegroundService(intent)
                    } else {
                        startService(intent)
                    }
                } else {
                    Toast.makeText(
                        this@MainActivity,
                        "Bitte zuerst Overlay erlauben!",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        })

        layout.addView(Button(this).apply {
            text = "Overlay ausblenden"
            setOnClickListener {
                stopService(
                    Intent(
                        this@MainActivity,
                        ClimberOverlayService::class.java
                    )
                )
            }
        })

        setContentView(layout)
    }
}
