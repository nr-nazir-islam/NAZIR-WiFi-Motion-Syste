package com.nazir.wifimotion

import android.app.Activity
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.os.Build
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val provider: CsiProvider = UnsupportedCsiProvider()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 28, 22, 18)
            setBackgroundColor(Color.rgb(10, 16, 28))
        }

        fun text(value: String, size: Float, color: Int = Color.WHITE) =
            TextView(this).apply {
                this.text = value
                textSize = size
                setTextColor(color)
                setPadding(0, 8, 0, 8)
            }

        root.addView(text("NAZIR 3D CSI", 26f))
        root.addView(text("ROOTLESS • RAW CSI ONLY • NO RSSI", 12f, Color.rgb(100, 210, 190)))
        root.addView(text("Device: ${Build.MANUFACTURER} ${Build.MODEL}\nAndroid: ${Build.VERSION.RELEASE} (API ${Build.VERSION.SDK_INT})", 14f))
        root.addView(text(
            if (provider.isSupported()) "CSI READY" else "CSI NOT AVAILABLE",
            20f,
            if (provider.isSupported()) Color.GREEN else Color.rgb(255, 170, 90)
        ))
        root.addView(text(
            "This phone has no verified raw-CSI backend in this build. " +
            "No RSSI data is collected and no fake CSI values are generated.",
            14f, Color.LTGRAY
        ))
        root.addView(RoomPreview(this), LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f
        ))
        root.addView(text(
            "3D room is a visual preview only. It does not represent detected people. " +
            "A compatible vendor CSI driver/backend is required for real sensing.",
            12f, Color.LTGRAY
        ))
        setContentView(root)
    }
}

private class RoomPreview(context: android.content.Context) : View(context) {
    private val p = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(70, 190, 220)
        style = Paint.Style.STROKE
        strokeWidth = 2.5f
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawColor(Color.rgb(14, 24, 40))
        val w = width.toFloat()
        val h = height.toFloat()
        val cx = w / 2f
        val top = h * 0.20f
        val bottom = h * 0.78f
        val half = w * 0.30f
        val depth = w * 0.14f

        // Perspective wireframe room preview (UI only; not sensor output).
        val a = Pair(cx - half, top + depth)
        val b = Pair(cx + half, top + depth)
        val c = Pair(cx + half, bottom + depth)
        val d = Pair(cx - half, bottom + depth)
        val e = Pair(cx - half + depth, top)
        val f = Pair(cx + half + depth, top)
        val g = Pair(cx + half + depth, bottom)
        val hh = Pair(cx - half + depth, bottom)

        fun line(x1: Pair<Float, Float>, x2: Pair<Float, Float>) {
            canvas.drawLine(x1.first, x1.second, x2.first, x2.second, p)
        }
        listOf(a to b, b to c, c to d, d to a, a to e, b to f, c to g,
            d to hh, e to f, f to g, g to hh, hh to e).forEach { line(it.first, it.second) }

        p.color = Color.rgb(145, 160, 180)
        p.textSize = 30f
        p.style = Paint.Style.FILL
        canvas.drawText("3D ROOM PREVIEW", 24f, h - 28f, p)
    }
}
