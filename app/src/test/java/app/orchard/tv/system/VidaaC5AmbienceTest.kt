package app.orchard.tv.system

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class VidaaC5AmbienceTest {
    @Test fun followsNativeMinutesAndOff() {
        assertEquals(60_000L, VidaaC5Ambience.configuredDelayMs(1, 1))
        assertEquals(300_000L, VidaaC5Ambience.configuredDelayMs(1, 5))
        assertEquals(600_000L, VidaaC5Ambience.configuredDelayMs(1, 10))
        assertNull(VidaaC5Ambience.configuredDelayMs(0, 5))
        assertNull(VidaaC5Ambience.configuredDelayMs(1, 0))
        assertNull(VidaaC5Ambience.configuredDelayMs(1, -1))
    }
    @Test fun callsOnlyNativeEntry() {
        val intent = VidaaC5Ambience.intent()
        assertEquals("com.vt.ambiencelife.DREAM_START", intent.action)
        assertEquals("com.vt.ambiencelife.MainActivity", intent.component?.className)
        assertEquals("com.vt.ambiencelife", intent.component?.packageName)
    }
    @Test fun absentVendorEntryIsNotStarted() {
        assertNull(VidaaC5Ambience.delayMs(RuntimeEnvironment.getApplication()))
        assertFalse(VidaaC5Ambience.open(RuntimeEnvironment.getApplication()))
    }
}