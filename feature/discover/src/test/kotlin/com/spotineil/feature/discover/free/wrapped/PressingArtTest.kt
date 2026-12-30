package com.spotineil.feature.discover.free.wrapped

import org.junit.Assert.assertEquals
import org.junit.Test

class PressingArtTest {
    @Test fun proportionalGroovesFollowPlayCount() {
        assertEquals(listOf(320f, 160f, 80f), grooveSweeps(listOf(4, 2, 1)))
        assertEquals(listOf(320f, 320f), grooveSweeps(listOf(1, 1)))
    }

    @Test fun blankRecordsHaveNoPaintedGrooves() {
        assertEquals(emptyList<Float>(), grooveSweeps(emptyList()))
        assertEquals(listOf(0f), grooveSweeps(listOf(0)))
    }
}
