package com.spotineil.app

import android.app.Activity
import android.app.Application
import android.content.Context
import android.view.View
import android.window.SplashScreenView
import androidx.core.splashscreen.SplashScreenViewProvider
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], application = Application::class)
class VinchordLaunchTest {
    @Test
    fun missingSystemIconDismissesSplashWithoutAnimating() {
        Robolectric.buildActivity(Activity::class.java).setup().use { controller ->
            val activity = controller.get()
            // The system and AndroidX own these constructors. Simulate a real handoff
            // with no icon child, as reported on Android 17, without mocking the getter.
            val splash = SplashScreenView::class.java.getConstructor(Context::class.java)
                .newInstance(activity)
            splash.right = 720
            splash.bottom = 1600
            assertEquals(View.VISIBLE, splash.visibility)
            val provider = SplashScreenViewProvider::class.java
                .getConstructor(SplashScreenView::class.java, Activity::class.java)
                .newInstance(splash, activity)
            assertNull(splash.iconView)
            provider.playVinchordExit()
            assertEquals(View.GONE, splash.visibility)
        }
    }
}
