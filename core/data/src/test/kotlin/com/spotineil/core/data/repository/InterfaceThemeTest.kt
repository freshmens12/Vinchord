package com.spotineil.core.data.repository

import androidx.datastore.preferences.core.mutablePreferencesOf
import com.spotineil.core.model.AccentColor
import com.spotineil.core.model.InterfaceTheme
import com.spotineil.core.model.ThemeMode
import com.spotineil.core.model.UserSettings
import org.junit.Assert.assertEquals
import org.junit.Test

class InterfaceThemeTest {
    @Test fun launchAnimationHasItsOwnOptOut() {
        val defaults = UserSettings()
        assertEquals(true, defaults.launchAnimation)
        val settings = defaults.copy(launchAnimation = false)
        assertEquals(false, settings.reduceMotion)
        assertEquals(false, settings.copy(interfaceTheme = InterfaceTheme.Spotify).launchAnimation)
    }

    @Test fun defaultAndUpgradeUseVinchord() {
        val prefs = mutablePreferencesOf(THEME_KEY to "HighContrast", LEGACY_ACCENT to "Green")
        assertEquals(InterfaceTheme.Vinchord, prefs.interfaceTheme())
        assertEquals(InterfaceTheme.Vinchord, UserSettings().interfaceTheme)
        assertEquals(AccentColor.Coral, UserSettings().accent)
        prefs[INTERFACE_KEY] = "unknown"
        assertEquals(InterfaceTheme.Vinchord, prefs.interfaceTheme())
    }

    @Test fun switchingKeepsBothAccentsAndThePalette() {
        val prefs = mutablePreferencesOf(THEME_KEY to ThemeMode.LiquidGlass.name, LEGACY_ACCENT to "Blue")
        prefs[prefs.interfaceTheme().accentKey()] = "Coral"
        prefs[INTERFACE_KEY] = "Spotify"
        assertEquals(InterfaceTheme.Spotify, prefs.interfaceTheme())
        assertEquals("Blue", prefs[prefs.interfaceTheme().accentKey()])
        prefs[INTERFACE_KEY] = "Vinchord"
        assertEquals("Coral", prefs[prefs.interfaceTheme().accentKey()])
        assertEquals("LiquidGlass", prefs[THEME_KEY])
    }

    @Test fun backupRestoresBothAccentsForEitherSelectedLayout() {
        for (layout in InterfaceTheme.entries) {
            val original = mutablePreferencesOf(
                INTERFACE_KEY to layout.name, VINCHORD_ACCENT to "Orange", LEGACY_ACCENT to "Blue",
            )
            val restored = mutablePreferencesOf()
            val saved = original.backupAppearance()
            assertEquals(if (layout == InterfaceTheme.Vinchord) "Orange" else "Blue", saved["accent"])
            restored.restoreAppearance(saved)
            assertEquals(layout, restored.interfaceTheme())
            assertEquals("Orange", restored[VINCHORD_ACCENT])
            assertEquals("Blue", restored[LEGACY_ACCENT])
        }
    }

    @Test fun olderAndUnknownBackupsPreserveOtherLayoutColors() {
        val prefs = mutablePreferencesOf(VINCHORD_ACCENT to "Purple")
        prefs.restoreAppearance(mapOf("accent" to "Teal"))
        assertEquals("Teal", prefs[LEGACY_ACCENT])
        assertEquals("Purple", prefs[VINCHORD_ACCENT])
        assertEquals(InterfaceTheme.Vinchord, prefs.interfaceTheme())
        prefs.restoreAppearance(mapOf("interfaceTheme" to "Spotify", "accent" to "Blue"))
        prefs.restoreAppearance(mapOf("interfaceTheme" to "Future", "accent" to "Pink", "vinchordAccent" to "Unknown"))
        assertEquals("Blue", prefs[LEGACY_ACCENT])
        assertEquals("Purple", prefs[VINCHORD_ACCENT])
        assertEquals(InterfaceTheme.Spotify, prefs.interfaceTheme())
    }

    @Test fun bothDownloadLocationsRemainVisible() {
        assertEquals(listOf("Music/Vinchord/%", "Music/Spotineil/%"), downloadPaths(null).toList())
        assertEquals("Music/Mixes/%", downloadPaths("Music/Mixes/").last())
    }
}
