package com.marketguardian

import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.os.IBinder
import android.speech.tts.TextToSpeech
import android.view.Gravity
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale
import kotlin.math.max

class FloatingPanelService : Service(), TextToSpeech.OnInitListener {
    private lateinit var wm: WindowManager
    private var panel: LinearLayout? = null
    private var tts: TextToSpeech? = null
    private var expanded = false
    private var widthPx = 260
    private var heightPx = 116

    override fun onCreate() {
        super.onCreate()
        wm = getSystemService(WINDOW_SERVICE) as WindowManager
        tts = TextToSpeech(this, this)
        showPanel()
    }

    private fun showPanel() {
        if (panel != null) return
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(14, 10, 14, 10)
            setBackgroundColor(0xEE20252B.toInt())
        }
        val header = TextView(this).apply {
            text = "🤖 AI MARKET GUARDIAN   ↕"
            textSize = 14f
            setTextColor(0xFFFFFFFF.toInt())
            setPadding(2, 2, 2, 10)
        }
        root.addView(header)
        val status = TextView(this).apply {
            text = "XAUUSD  •  MENUNGGU DATA\nBelum ada sinyal live"
            textSize = 13f
            setTextColor(0xFFFFFFFF.toInt())
        }
        root.addView(status)
        val controls = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val resize = Button(this).apply {
            text = "BESAR / KECIL"
            textSize = 9f
            setOnClickListener {
                expanded = !expanded
                status.text = if (expanded)
                    "XAUUSD  •  MENUNGGU DATA\nTrend: belum dianalisis\nEntry / SL / TP: belum tersedia\nGlobal news: belum terhubung"
                else "XAUUSD  •  MENUNGGU DATA\nBelum ada sinyal live"
                val p = panel?.layoutParams as? WindowManager.LayoutParams
                p?.width = if (expanded) dp(310) else dp(260)
                p?.height = WindowManager.LayoutParams.WRAP_CONTENT
                if (p != null) wm.updateViewLayout(root, p)
            }
        }
        val voice = Button(this).apply {
            text = "SUARA"
            textSize = 9f
            setOnClickListener {
                tts?.speak("AI Market Guardian aktif. Menunggu data market.", TextToSpeech.QUEUE_FLUSH, null, "guardian")
            }
        }
        val close = Button(this).apply {
            text = "TUTUP"
            textSize = 9f
            setOnClickListener { stopSelf() }
        }
        controls.addView(resize)
        controls.addView(voice)
        controls.addView(close)
        root.addView(controls)

        val params = WindowManager.LayoutParams(
            dp(widthPx), WindowManager.LayoutParams.WRAP_CONTENT,
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
            else @Suppress("DEPRECATION") WindowManager.LayoutParams.TYPE_PHONE,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = dp(12); y = dp(120)
        }
        header.setOnTouchListener(object : android.view.View.OnTouchListener {
            private var startX = 0
            private var startY = 0
            private var touchX = 0f
            private var touchY = 0f
            override fun onTouch(v: android.view.View, event: MotionEvent): Boolean {
                when (event.action) {
                    MotionEvent.ACTION_DOWN -> {
                        startX = params.x; startY = params.y
                        touchX = event.rawX; touchY = event.rawY
                        return true
                    }
                    MotionEvent.ACTION_MOVE -> {
                        params.x = startX + (event.rawX - touchX).toInt()
                        params.y = startY + (event.rawY - touchY).toInt()
                        wm.updateViewLayout(root, params)
                        return true
                    }
                }
                return false
            }
        })
        panel = root
        wm.addView(root, params)
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) tts?.language = Locale("id", "ID")
    }
    override fun onDestroy() {
        panel?.let { wm.removeView(it) }
        panel = null
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
    override fun onBind(intent: Intent?): IBinder? = null
}
