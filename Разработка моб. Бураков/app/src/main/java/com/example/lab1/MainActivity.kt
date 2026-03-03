package com.example.lab1

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.os.Bundle
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.PI
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        title = "ЛР №1 — Автор: Бураков Никита Олегович"

        val container = findViewById<FrameLayout>(R.id.drawing_container)
        container.addView(DrawingView(this))
    }
}

class DrawingView(context: Context) : View(context) {

    private val paint = Paint().apply { isAntiAlias = true }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val w = width.toFloat()
        val h = height.toFloat()
        val cx = w / 2f
        val cy = h / 2f

        canvas.drawColor(Color.WHITE)

        // ---------------------------
        // ЗАДАНИЕ 3 (вариант 14):
        // Розовый круг: S = Sэкрана / 3
        // ---------------------------
        val screenArea = w * h
        val circleArea = screenArea / 3f
        var r = sqrt(circleArea / PI.toFloat())


        val maxR = 0.42f * minOf(w, h)
        if (r > maxR) r = maxR
        if (r < 75f) r = 75f

        paint.style = Paint.Style.FILL
        paint.color = Color.parseColor("#FF69B4")
        canvas.drawCircle(cx, h * 0.30f, r, paint)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 6f
        paint.color = Color.parseColor("#DB2777")
        canvas.drawCircle(cx, h * 0.30f, r, paint)

        // ---------------------------
        // ЗАДАНИЕ 4 (вариант 14):
        // Кнопочный телефон
        // ---------------------------

        val phoneW = w * 0.62f
        val phoneH = h * 0.60f
        val left = cx - phoneW / 2f
        val top = h * 0.38f
        val right = cx + phoneW / 2f
        val bottom = top + phoneH


        paint.style = Paint.Style.FILL
        paint.color = Color.parseColor("#374151")
        canvas.drawRoundRect(left, top, right, bottom, 48f, 48f, paint)


        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 5f
        paint.color = Color.parseColor("#111827")
        canvas.drawRoundRect(left, top, right, bottom, 48f, 48f, paint)

        val screenPad = phoneW * 0.10f
        val screenLeft = left + screenPad
        val screenRight = right - screenPad
        val screenTop = top + phoneH * 0.08f
        val screenBottom = top + phoneH * 0.28f

        paint.style = Paint.Style.FILL
        paint.color = Color.parseColor("#D1FAE5")
        canvas.drawRoundRect(screenLeft, screenTop, screenRight, screenBottom, 18f, 18f, paint)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 4f
        paint.color = Color.parseColor("#065F46")
        canvas.drawRoundRect(screenLeft, screenTop, screenRight, screenBottom, 18f, 18f, paint)

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 6f
        paint.color = Color.parseColor("#9CA3AF")
        val spY = top + phoneH * 0.05f
        val spX1 = cx - phoneW * 0.12f
        val spX2 = cx + phoneW * 0.12f
        canvas.drawLine(spX1, spY, spX2, spY, paint)

        val keysTop = top + phoneH * 0.34f
        val keysBottom = bottom - phoneH * 0.08f
        val keysLeft = left + phoneW * 0.12f
        val keysRight = right - phoneW * 0.12f

        val cols = 3
        val rows = 4
        val cellW = (keysRight - keysLeft) / cols
        val cellH = (keysBottom - keysTop) / rows
        val keyR = minOf(cellW, cellH) * 0.34f

        paint.style = Paint.Style.STROKE
        paint.strokeWidth = 3f
        paint.color = Color.parseColor("#6B7280")

        for (c in 1 until cols) {
            val x = keysLeft + c * cellW
            canvas.drawLine(x, keysTop, x, keysBottom, paint)
        }

        for (rI in 1 until rows) {
            val y = keysTop + rI * cellH
            canvas.drawLine(keysLeft, y, keysRight, y, paint)
        }


        paint.style = Paint.Style.FILL
        paint.color = Color.parseColor("#F3F4F6")
        for (rI in 0 until rows) {
            for (c in 0 until cols) {
                val kx = keysLeft + c * cellW + cellW / 2f
                val ky = keysTop + rI * cellH + cellH / 2f
                canvas.drawCircle(kx, ky, keyR, paint)
            }
        }


        val callX = keysLeft + cellW / 2f
        val callY = keysTop + cellH / 2f
        paint.color = Color.parseColor("#22C55E")
        canvas.drawCircle(callX, callY, keyR, paint)

        val endX = keysLeft + 2 * cellW + cellW / 2f
        val endY = keysTop + cellH / 2f
        paint.color = Color.parseColor("#EF4444")
        canvas.drawCircle(endX, endY, keyR, paint)


        paint.style = Paint.Style.FILL
        paint.color = Color.parseColor("#065F46")
        paint.textAlign = Paint.Align.CENTER
        paint.textSize = 32f
        canvas.drawText("HELLO", cx, screenTop + (screenBottom - screenTop) * 0.65f, paint)
    }
}
