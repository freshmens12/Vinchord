package com.spotineil.core.designsystem.theme

import androidx.compose.ui.graphics.Color
import com.spotineil.core.model.AccentColor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class LiquidGlassThemeTest {
    @Test fun keepsWallpaperVisibleAndButtonsReadable() {
        for (accent in AccentColor.entries) {
            val scheme = liquidGlassScheme(Color(accent.argb))
            assertEquals(Color.Transparent, scheme.background)
            assertEquals(Color.Transparent, scheme.surface)
            assertEquals(Color(accent.argb), scheme.primary)
            assertTrue(accent.name, contrastRatio(scheme.onPrimary, scheme.primary) >= 4.5f)
            assertTrue(accent.name, contrastRatio(scheme.onSurfaceVariant, LiquidBase) >= 7f)
        }
    }
}
