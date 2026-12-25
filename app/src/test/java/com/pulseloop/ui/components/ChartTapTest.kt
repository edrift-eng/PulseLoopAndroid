package com.pulseloop.ui.components

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ChartTapTest {
    @Test
    fun `quick lift in place is a tap`() {
        assertTrue(isChartTap(durationMs = 80, distancePx = 4f, touchSlopPx = 24f))
    }

    @Test
    fun `drag past touch slop is not a tap`() {
        assertFalse(isChartTap(durationMs = 80, distancePx = 60f, touchSlopPx = 24f))
    }

    @Test
    fun `long press is not a tap`() {
        assertFalse(isChartTap(durationMs = 500, distancePx = 4f, touchSlopPx = 24f))
    }
}
