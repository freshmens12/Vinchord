package com.spotineil.feature.discover.free.wrapped

import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.SweepGradient
import android.graphics.Typeface
import com.spotineil.core.data.repository.ListeningSummary

/** Outer groove is track one. The longest arc is one full turn less the lead-out gap. */
internal fun grooveSweeps(plays: List<Int>): List<Float> {
    val peak = plays.maxOrNull()?.coerceAtLeast(1) ?: 1
    return plays.map { 320f * it.coerceAtLeast(0) / peak }
}

internal val trackInks = intArrayOf(
    0xFFFF775F.toInt(), 0xFFFFCE7A.toInt(), 0xFF5CE2CC.toInt(), 0xFFBBABFF.toInt(), 0xFFFA94CD.toInt(),
)

/** One master drawing for the sleeve, the player and the exported print. */
internal class PressingArt(summary: ListeningSummary?) {
    private val sweeps = grooveSweeps(summary?.topSongs.orEmpty().take(5).map { it.plays })
    private val ink = Paint(Paint.ANTI_ALIAS_FLAG)
    private val sheen = SweepGradient(0f, 0f, intArrayOf(
        0xFF11151D.toInt(), 0xFF3D424B.toInt(), 0xFF14131B.toInt(), 0xFF0D0F16.toInt(),
        0xFF343342.toInt(), 0xFF18171D.toInt(), 0xFF11151D.toInt(),
    ), null)

    fun print(canvas: Canvas, x: Float, y: Float, radius: Float) {
        canvas.save()
        canvas.translate(x, y)
        canvas.scale(radius / 100f, radius / 100f)
        ink.style = Paint.Style.FILL
        ink.shader = sheen
        canvas.drawCircle(0f, 0f, 100f, ink)
        ink.shader = null
        ink.style = Paint.Style.STROKE
        ink.strokeWidth = 0.65f
        ink.color = 0x32FFFFFF
        repeat(24) { canvas.drawCircle(0f, 0f, 98f - it * 2.7f, ink) }
        ink.strokeCap = Paint.Cap.ROUND
        ink.strokeWidth = 4.5f
        sweeps.forEachIndexed { i, sweep ->
            val r = 90f - i * 11f
            ink.color = trackInks[i]
            canvas.drawArc(-r, -r, r, r, -78f + i * 24f, sweep, false, ink)
        }
        ink.style = Paint.Style.FILL
        ink.color = 0xFFFF654F.toInt()
        canvas.drawCircle(0f, 0f, 32f, ink)
        ink.color = 0xFF19141A.toInt()
        ink.textAlign = Paint.Align.CENTER
        ink.textSize = 19f
        ink.typeface = Typeface.DEFAULT_BOLD
        canvas.drawText("V", 0f, -8f, ink)
        ink.color = 0xFFFFF0CE.toInt()
        canvas.drawCircle(0f, 0f, 4.5f, ink)
        ink.color = 0xFF101118.toInt()
        canvas.drawCircle(0f, 0f, 2.3f, ink)
        ink.strokeWidth = 2f
        canvas.drawLine(-9f, 14f, 9f, 14f, ink)
        canvas.restore()
    }
}
