package com.example.presencemanager

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class ProgressionView(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private var progression = 75
    private val bounds = RectF()

    private val bgPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.LTGRAY
        style = Paint.Style.STROKE
        strokeWidth = 18f
    }

    private val arcPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(30, 58, 95)
        style = Paint.Style.STROKE
        strokeCap = Paint.Cap.ROUND
        strokeWidth = 18f
    }

    private val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(30, 58, 95)
        textSize = 44f
        textAlign = Paint.Align.CENTER
        isFakeBoldText = true
    }

    fun setProgressionValeur(valeur: Int) {
        progression = valeur.coerceIn(0, 100)
        invalidate()
    }

    fun getProgressionValeur(): Int = progression

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val cx = width / 2f
        val cy = height / 2f
        val radius = minOf(width, height) * 0.35f
        bounds.set(cx - radius, cy - radius, cx + radius, cy + radius)

        // Cercle de fond
        canvas.drawOval(bounds, bgPaint)

        // Arc de progression
        val sweepAngle = 360f * progression / 100f
        canvas.drawArc(bounds, -90f, sweepAngle, false, arcPaint)

        // Texte au centre
        val baseline = cy - (textPaint.ascent() + textPaint.descent()) / 2f
        canvas.drawText("$progression %", cx, baseline, textPaint)
    }
}
