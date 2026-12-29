package com.example.mlbbranktracker

import android.app.Activity
import android.os.Bundle
import android.widget.TextView
import android.widget.LinearLayout
import android.view.Gravity
import android.graphics.Color
import android.view.ViewGroup
import android.widget.Button

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pad = (20 * resources.displayMetrics.density).toInt()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(Color.rgb(246, 247, 249))
        }

        val title = TextView(this).apply {
            text = "MLBB Rank Tracker"
            textSize = 24f
            setTextColor(Color.rgb(35, 39, 48))
        }
        val info = TextView(this).apply {
            text = "\nAkun tersimpan dalam rancangan:\nUser ID: 1243948919\nZone ID: 16570\n\nStatus: Menunggu sumber data statistik yang kompatibel.\n\nWidget saat ini memakai placeholder. Rank, win rate, match, hero stats, dan riwayat belum diambil dari akun asli."
            textSize = 16f
            setTextColor(Color.rgb(80, 86, 98))
        }
        val note = TextView(this).apply {
            text = "\nKeamanan: aplikasi tidak meminta password atau OTP."
            textSize = 14f
            setTextColor(Color.rgb(80, 86, 98))
        }
        layout.addView(title)
        layout.addView(info)
        layout.addView(note)
        setContentView(layout)
    }
}
