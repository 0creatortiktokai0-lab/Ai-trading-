package com.marketguardian

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(36, 48, 36, 24)
        }
        layout.addView(TextView(this).apply {
            text = "AI MARKET GUARDIAN\nXAUUSD • Android"
            textSize = 24f
        })
        layout.addView(TextView(this).apply {
            text = "Versi awal: panel mengambang dan kontrol suara. Analisis chart, data global, serta sinyal live akan ditambahkan pada tahap berikutnya."
            textSize = 16f
            setPadding(0, 24, 0, 24)
        })
        val permissionButton = Button(this).apply {
            text = "1. Izinkan tampil di atas aplikasi lain"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    val intent = Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:$packageName"))
                    startActivity(intent)
                } else {
                    Toast.makeText(this@MainActivity, "Izin overlay sudah aktif", Toast.LENGTH_SHORT).show()
                }
            }
        }
        layout.addView(permissionButton)
        layout.addView(Button(this).apply {
            text = "2. Tampilkan panel AI"
            setOnClickListener {
                if (!Settings.canDrawOverlays(this@MainActivity)) {
                    Toast.makeText(this@MainActivity, "Aktifkan izin overlay terlebih dahulu", Toast.LENGTH_LONG).show()
                } else {
                    startService(Intent(this@MainActivity, FloatingPanelService::class.java))
                }
            }
        })
        layout.addView(Button(this).apply {
            text = "Hentikan panel"
            setOnClickListener {
                stopService(Intent(this@MainActivity, FloatingPanelService::class.java))
            }
        })
        setContentView(layout)
    }
}
