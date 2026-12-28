package app.orchard.tv.ui.home

import app.orchard.tv.settings.FocusStyle
import app.orchard.tv.settings.HomePlateStyle
import org.junit.Assert.*
import org.junit.Test

class C5CustomTest {
    @Test fun memoryUsesAvailableRatherThanFree() {
        assertEquals(75, memoryPercent(3000, 750))
        assertEquals(0, memoryPercent(3000, 4000))
        assertEquals(100, memoryPercent(3000, 0))
        assertNull(memoryPercent(0, 0))
        assertNull(memoryPercent(3000, -1))
    }

    @Test fun throughputUsesActualElapsedTimeAndRejectsResetCounters() {
        assertEquals(1024.0, rateBytes(100, 3172, 3000)!!, 0.001)
        assertEquals(0.0, rateBytes(50, 50, 3000)!!, 0.001)
        assertNull(rateBytes(-1, 200, 3000))
        assertNull(rateBytes(200, 100, 3000))
        assertNull(rateBytes(100, 200, 0))
    }

    @Test fun shelfOffsetReturnsMonotonicallyWithoutOvershoot() {
        var previous = shelfOffsetPx(200f, 0f)
        for (i in 2000 downTo 0) {
            val current = shelfOffsetPx(i / 10f, 0f)
            assertTrue(current >= previous && current <= 0)
            previous = current
        }
        assertEquals(0, previous)
        assertEquals(-16, shelfOffsetPx(10.4f, 5.6f))
    }

    @Test fun styleKeysRoundTrip() {
        for (style in FocusStyle.entries) assertEquals(style, FocusStyle.of(style.key))
        for (style in HomePlateStyle.entries) assertEquals(style, HomePlateStyle.of(style.key))
        assertNull(HomePlateStyle.of("bad"))
    }
}
