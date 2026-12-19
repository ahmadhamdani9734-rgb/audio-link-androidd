package com.audiolink.app

import android.app.Activity
import android.os.Bundle
import android.Manifest
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.Gravity

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        val title = TextView(this).apply {
            text = "AUDIO LINK"
            textSize = 28f
            gravity = Gravity.CENTER
        }

        val info = TextView(this).apply {
            text = "Pemancar dan Penerima Audio"
            textSize = 16f
            gravity = Gravity.CENTER
        }

        val start = Button(this).apply {
            text = "MULAI SIARAN"
            setOnClickListener {
                if (checkSelfPermission(Manifest.permission.RECORD_AUDIO)
                    != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(
                        arrayOf(Manifest.permission.RECORD_AUDIO), 100
                    )
                } else {
                    info.text = "Izin mikrofon tersedia"
                }
            }
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(start)
        setContentView(layout)
    }
}
