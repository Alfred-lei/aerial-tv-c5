package app.orchard.tv.system

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class VidaaC5PanelsTest {
    @Test fun onlyKnownBoardAndModel() {
        assertTrue(VidaaC5Panels.isC5("LASER_MICRO_L7S_3G", "VIDAA_TV"))
        assertFalse(VidaaC5Panels.isC5("OTHER", "VIDAA_TV"))
        assertFalse(VidaaC5Panels.isC5("LASER_MICRO_L7S_3G", "OTHER"))
    }
    @Test fun shortcutsUseOriginalReceiverAndIDs() {
        val picture = VidaaC5Panels.modeIntent(VidaaC5Panels.Panel.Picture)
        val sound = VidaaC5Panels.modeIntent(VidaaC5Panels.Panel.Sound)
        assertEquals("com.hisense.tv.launch_settings_third", picture.action)
        assertEquals("com.android.tv.settings", picture.component?.packageName)
        assertEquals("com.hisense.systemsettings.LaunchSettingsReceiver", picture.component?.className)
        assertEquals(11, picture.getIntExtra("third_extra", -1))
        assertEquals(21, sound.getIntExtra("third_extra", -1))
    }
    @Test fun absentOrDifferentDeviceHasNoVendorShortcut() {
        val context = RuntimeEnvironment.getApplication()
        assertFalse(VidaaC5Panels.supportsModes(context))
    }
}