package app.orchard.tv.system

import android.content.ComponentName
import android.content.Context
import android.content.pm.ApplicationInfo
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.RuntimeEnvironment
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class VidaaMemoryCleanerTest {
    private val context: Context = RuntimeEnvironment.getApplication()
    private val component = ComponentName("com.hisense.vidaaassistant", "com.hisense.vidaaassistant.accelerate.AccelerateActivity")
    private fun addSystem(system: Boolean = true, exported: Boolean = true, permission: String? = null) {
        val app = ApplicationInfo().apply {
            packageName = component.packageName
            enabled = true
            flags = if (system) ApplicationInfo.FLAG_SYSTEM else 0
        }
        val activity = android.content.pm.ActivityInfo().apply {
            packageName = component.packageName
            name = component.className
            applicationInfo = app
            this.exported = exported
            enabled = true
            this.permission = permission
        }
        shadowOf(context.packageManager).installPackage(android.content.pm.PackageInfo().apply {
            packageName = component.packageName
            applicationInfo = app
            activities = arrayOf(activity)
        })
    }
    @Test fun absentIsHidden() { assertNull(VidaaMemoryCleaner.intent(context)) }
    @Test fun systemEntryIsAvailable() {
        addSystem()
        val intent = VidaaMemoryCleaner.intent(context)
        assertEquals(component, intent?.component)
        assertEquals("hisense.tv.assistant.ACCELERATE", intent?.action)
    }
    @Test fun nonSystemIsRejected() { addSystem(system = false); assertNull(VidaaMemoryCleaner.intent(context)) }
    @Test fun privateEntryIsRejected() { addSystem(exported = false); assertNull(VidaaMemoryCleaner.intent(context)) }
    @Test fun permissionProtectedEntryIsRejected() { addSystem(permission = "android.permission.FORCE_STOP_PACKAGES"); assertNull(VidaaMemoryCleaner.intent(context)) }
}