package com.spotineil.app

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.graphics.Canvas
import android.graphics.Paint
import android.os.Build
import android.view.View
import android.view.ViewGroup
import android.view.animation.LinearInterpolator
import android.window.SplashScreenView
import androidx.core.splashscreen.SplashScreenViewProvider
import com.spotineil.core.designsystem.R as DesignR

/** Use the existing splash as the first frame. The icon and word finish centred as a pair. */
internal fun SplashScreenViewProvider.playVinchordExit() {
    val splash = view as? ViewGroup ?: return remove()
    // The system may omit the icon. AndroidX 1.0.1 asserts it is non-null
    // inside getIconView(), before a caller could check the result.
    val mark = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        (splash as? SplashScreenView)?.iconView ?: return remove()
    } else {
        iconView // AndroidX creates the icon itself on Android 10 and 11.
    }
    if (mark.width <= 0 || mark.height <= 0 || splash.width <= 0 || splash.height <= 0 ||
        !mark.isAttachedToWindow || !splash.isAttachedToWindow
    ) return remove()
    val res = splash.resources
    val dp = res.displayMetrics.density
    val name = res.getString(DesignR.string.vinchord_brand)
    val ink = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = res.getFont(DesignR.font.manrope_variable)
        setFontVariationSettings("'wght' 800")
        textSize = 40f * dp
        letterSpacing = -0.035f
        color = 0xFFFFF6E6.toInt()
    }
    val fit = minOf(1f, splash.width * 0.84f / (ink.measureText(name) + 66f * dp))
    ink.textSize *= fit
    val textWidth = ink.measureText(name)
    val gap = 12f * dp * fit
    val finalSize = 54f * dp * fit
    // Android 12+ sizes the icon view to the masked circle. AndroidX on 10–11 uses the full foreground.
    val diameter = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) mark.width.toFloat() else mark.width * 0.66f
    val origin = IntArray(2)
    val icon = IntArray(2)
    splash.getLocationInWindow(origin)
    mark.getLocationInWindow(icon)
    val centerX = icon[0] - origin[0] + mark.width / 2f
    val centerY = icon[1] - origin[1] + mark.height / 2f
    val baseline = centerY - (ink.ascent() + ink.descent()) / 2f
    val word = object : View(splash.context) {
        var leftEdge = 0f
        var reveal = 0f

        override fun onDraw(canvas: Canvas) {
            if (reveal <= 0f) return
            canvas.save()
            canvas.clipRect(leftEdge, 0f, leftEdge + (textWidth + dp) * reveal, height.toFloat())
            canvas.drawText(name, leftEdge, baseline, ink)
            canvas.restore()
        }
    }
    word.layout(0, 0, splash.width, splash.height)
    splash.overlay.add(word)
    ValueAnimator.ofFloat(0f, 600f).apply {
        duration = 600L
        interpolator = LinearInterpolator()
        addUpdateListener {
            val ms = it.animatedValue as Float
            val remaining = (1f - ms / 310f).coerceAtLeast(0f)
            val size = finalSize + (diameter - finalSize) * remaining * remaining * remaining
            mark.scaleX = size / diameter
            mark.scaleY = mark.scaleX
            mark.translationX = -(textWidth + gap) / 2f * smoothStep(ms, 70f, 385f)
            word.leftEdge = centerX + mark.translationX + size / 2f + gap
            word.reveal = smoothStep(ms, 155f, 370f)
            ink.alpha = (255f * smoothStep(ms, 150f, 287f)).toInt()
            word.invalidate()
            splash.alpha = 1f - smoothStep(ms, 478f, 600f)
        }
        addListener(object : AnimatorListenerAdapter() {
            override fun onAnimationEnd(animation: Animator) {
                splash.overlay.remove(word)
                this@playVinchordExit.remove()
            }
        })
        start()
    }
}

private fun smoothStep(ms: Float, start: Float, end: Float): Float {
    val t = ((ms - start) / (end - start)).coerceIn(0f, 1f)
    return t * t * (3f - 2f * t)
}
