package app.orchard.tv.apps

import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class NativeTileTest {
    @Test fun viddaAppsUseOriginalArtwork() {
        for (pkg in listOf("com.hisense.multiscreen.screenhelper", "com.jamdeo.calendar",
            "com.jamdeo.screensaver", "com.vision.palette", "com.vision.aibook")) {
            assertTrue(pkg, AppCatalog.nativeFirmwareArt(pkg))
        }
        assertFalse(AppCatalog.nativeFirmwareArt("tv.emby.embyatv"))
    }

    @Test fun roundedPlateExtendsWithoutRecoloringOpaqueArtwork() {
        val n = 20
        val blue = 0xff3561da.toInt()
        val pink = 0xffd054a6.toInt()
        val pixels = IntArray(n * n) { blue }
        pixels[0] = 0; pixels[n - 1] = 0; pixels[n * (n - 1)] = 0; pixels[n * n - 1] = 0
        pixels[n * 10 + 10] = pink
        assertTrue(TileArtFactory.extendNativePlate(pixels, n))
        assertEquals(blue, pixels[0])
        assertEquals(pink, pixels[n * 10 + 10])
        assertTrue(pixels.all { it ushr 24 == 255 })
    }

    @Test fun transparentLogoIsNotTreatedAsFullPlate() {
        val pixels = IntArray(400)
        pixels[210] = 0xffaa44cc.toInt()
        val before = pixels.copyOf()
        assertFalse(TileArtFactory.extendNativePlate(pixels, 20))
        assertArrayEquals(before, pixels)
    }
}