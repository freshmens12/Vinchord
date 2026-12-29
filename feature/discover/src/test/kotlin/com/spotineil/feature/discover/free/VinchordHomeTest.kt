package com.spotineil.feature.discover.free

import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.spotineil.core.designsystem.theme.SpotineilTheme
import com.spotineil.core.model.InterfaceTheme
import com.spotineil.core.model.YouTubeVideo
import org.junit.Assert.assertEquals
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [34])
class VinchordHomeTest {
    @get:Rule val compose = createComposeRule()

    @Test fun switchingLayoutKeepsTheSameFilterAndCallback() {
        val theme = mutableStateOf(InterfaceTheme.Vinchord)
        val chosen = mutableStateOf("All")
        compose.setContent {
            SpotineilTheme(interfaceTheme = theme.value) {
                FilterPills(listOf("All", "Music"), chosen.value, { it }, { chosen.value = it })
            }
        }
        compose.onNodeWithText("Music").performClick()
        compose.runOnIdle { theme.value = InterfaceTheme.Spotify }
        compose.onNodeWithText("Music").assertIsDisplayed()
        assertEquals("Music", chosen.value)
        compose.onNodeWithText("All").performClick()
        assertEquals("All", chosen.value)
    }

    @Test fun recordShelfWorksBeforeAndAfterChartsLoad() {
        val songs = mutableStateOf(emptyList<YouTubeVideo>())
        val calls = mutableListOf<String>()
        compose.setContent {
            SpotineilTheme {
                RecordShelf(songs.value, 2, { calls += "liked" }) { calls += "song $it" }
            }
        }
        compose.onNodeWithText("Liked Songs").performClick()
        compose.runOnIdle { songs.value = listOf(YouTubeVideo("1", "Test Song", "Artist", null, 120000)) }
        compose.onNodeWithText("Play").performClick()
        assertEquals(listOf("liked", "song 0"), calls)
    }
}
