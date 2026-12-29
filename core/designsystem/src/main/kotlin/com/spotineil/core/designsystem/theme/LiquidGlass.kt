package com.spotineil.core.designsystem.theme

import android.os.Build
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.kyant.backdrop.Backdrop
import com.kyant.backdrop.backdrops.LayerBackdrop
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberCombinedBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import com.kyant.backdrop.drawBackdrop
import com.kyant.backdrop.effects.blur
import com.kyant.backdrop.effects.lens
import com.kyant.backdrop.effects.vibrancy
import com.kyant.backdrop.highlight.Highlight

val LocalLiquidGlass = staticCompositionLocalOf { false }
internal val LiquidBase = Color(0xFF0B1123)
internal val LiquidOverlay = Color(0xFA192139)

// Cards sample the wallpaper. Only controls above the scrolling content sample both
// layers. Keeping the controls out of their own source avoids a RenderNode cycle.
internal class LiquidLayers(val wallpaper: LayerBackdrop, val page: LayerBackdrop, val combined: Backdrop)
internal val LocalLiquidLayers = staticCompositionLocalOf<LiquidLayers?> { null }

@Composable
internal fun rememberLiquidLayers(enabled: Boolean): LiquidLayers? {
    if (!enabled || Build.VERSION.SDK_INT < Build.VERSION_CODES.S || !LocalView.current.isHardwareAccelerated) return null
    val wallpaper = rememberLayerBackdrop()
    val page = rememberLayerBackdrop()
    val combined = rememberCombinedBackdrop(wallpaper, page)
    return remember(wallpaper, page, combined) { LiquidLayers(wallpaper, page, combined) }
}

@Composable
fun Modifier.liquidPage(): Modifier {
    val layers = LocalLiquidLayers.current ?: return this
    return layerBackdrop(layers.page)
}

@Composable
fun Modifier.liquidWallpaper(custom: Boolean): Modifier {
    if (!LocalLiquidGlass.current) return this
    val source = LocalLiquidLayers.current?.wallpaper
    val captured = if (source == null) this else layerBackdrop(source)
    if (custom) return captured
    val accent = androidx.compose.material3.MaterialTheme.colorScheme.primary
    // Static record grooves let the refraction follow a scroll without an animation loop.
    return captured.drawWithCache {
        val w = size.width
        val h = size.height
        val unit = size.minDimension.coerceAtLeast(1f)
        val center = Offset(w * 1.13f, h * 0.25f)
        val bottom = Offset(-w * 0.12f, h * 0.88f)
        val indigo = Color(0xFF766BFF)
        val lagoon = Color(0xFF18D9E3)
        val tint = Brush.radialGradient(listOf(accent.copy(alpha = 0.46f), Color.Transparent),
            Offset(w * 0.03f, h * 0.09f), unit * 0.92f)
        val light = Brush.radialGradient(listOf(indigo.copy(alpha = 0.63f), Color.Transparent), center, unit * 1.16f)
        val cyan = Brush.radialGradient(listOf(lagoon.copy(alpha = 0.43f), Color.Transparent), bottom, unit * 1.08f)
        val rim = Brush.linearGradient(listOf(Color.Transparent, Color.White.copy(alpha = 0.22f), Color.Transparent),
            Offset(w * 0.34f, 0f), Offset(w, h * 0.55f))
        val groove = Stroke(0.8.dp.toPx())
        onDrawBehind {
            drawRect(LiquidBase)
            drawRect(tint)
            drawRect(light)
            drawRect(cyan)
            repeat(5) { i ->
                drawCircle(rim, unit * (0.64f + 0.023f * i), center, alpha = 1f - i * 0.18f, style = groove)
                drawCircle(Color.White.copy(alpha = 0.07f - 0.012f * i), unit * (0.83f + 0.023f * i), bottom, style = groove)
            }
        }
    }
}

private val sheen = Brush.linearGradient(listOf(
    Color.White.copy(alpha = 0.14f), Color.White.copy(alpha = 0.025f), Color(0x144CCBFF),
))
private val edge = Brush.linearGradient(listOf(
    Color(0xAAFFFFFF), Color(0x20FFFFFF), Color(0x16FFFFFF), Color(0x75BCF4FF),
))
private val glint = Highlight(width = 0.85.dp, alpha = 0.75f)

/** Dense grids use just the rim and sheen to avoid a blur pass for every tile. */
@Composable
fun Modifier.liquidTile(shape: Shape): Modifier =
    if (LocalLiquidGlass.current) background(sheen, shape).border(0.65.dp, edge, shape) else this

/** Draw the sliding selection on the bar so the tab hit areas always stay in place. */
@Composable
fun Modifier.liquidSelection(index: Int, count: Int): Modifier {
    if (index !in 0 until count) return this
    val accent = androidx.compose.material3.MaterialTheme.colorScheme.primary
    val page = animateFloatAsState(
        index.toFloat(), animationSpec = if (LocalReduceMotion.current) snap() else tween(250),
        label = "Selected glass tab",
    )
    return drawWithCache {
        val step = size.width / count
        val pill = Size(step, size.height)
        val corner = CornerRadius(size.height / 2f)
        val stroke = Stroke(0.9.dp.toPx())
        val tint = Brush.linearGradient(
            listOf(accent.copy(alpha = 0.48f), accent.copy(alpha = 0.22f)),
            end = Offset(step, size.height),
        )
        val rim = Brush.verticalGradient(listOf(Color(0x99FFFFFF), Color(0x17FFFFFF), Color(0x63FFFFFF)))
        onDrawBehind {
            val pos = if (layoutDirection == LayoutDirection.Rtl) count - 1 - page.value else page.value
            translate(left = pos * step) {
                drawRoundRect(tint, size = pill, cornerRadius = corner)
                drawRoundRect(rim, size = pill, cornerRadius = corner, style = stroke)
            }
        }
    }
}

/** The dedicated surface for a home card, search box, or overlaid playback control. */
@Composable
fun Modifier.liquidPanel(shape: Shape, floating: Boolean = false): Modifier {
    if (!LocalLiquidGlass.current) return this
    val layers = LocalLiquidLayers.current
    if (layers == null) {
        // Android 10–11 and software canvases have no RenderEffect. Keep labels legible
        // even with a bright photo or a list of album covers behind the navigation.
        return clip(shape).background(LiquidBase.copy(alpha = if (floating) 0.89f else 0.32f))
            .background(sheen).border(1.dp, edge, shape)
    }
    return drawBackdrop(
        backdrop = if (floating) layers.combined else layers.wallpaper,
        shape = { shape },
        effects = {
            vibrancy()
            blur((if (floating) 12.dp else 3.dp).toPx())
            // Backdrop skips its runtime shader on Android 12, keeping the blur.
            lens(12.dp.toPx(), 17.dp.toPx(), depthEffect = true)
        },
        shadow = null,
        highlight = { glint },
        onDrawSurface = {
            drawRect(LiquidBase.copy(alpha = if (floating) 0.52f else 0.22f))
            drawRect(sheen)
        },
    ).border(0.65.dp, edge, shape)
}
