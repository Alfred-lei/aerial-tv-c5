package app.orchard.tv.system

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager

/** Open only a verified, exported original VIDAA memory acceleration screen.
 * No process-killing permissions or background cleaning are requested by Aerial. */
internal object VidaaMemoryCleaner {
    private const val ACTION = "hisense.tv.assistant.ACCELERATE"
    private val component = ComponentName("com.hisense.vidaaassistant", "com.hisense.vidaaassistant.accelerate.AccelerateActivity")

    fun intent(context: Context): Intent? = runCatching {
        val pm = context.packageManager
        val info = pm.getActivityInfo(component, 0)
        if (!info.exported || !info.enabled || !info.applicationInfo.enabled ||
            info.applicationInfo.flags and (ApplicationInfo.FLAG_SYSTEM or ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) == 0 ||
            (!info.permission.isNullOrEmpty() && pm.checkPermission(info.permission, context.packageName) != PackageManager.PERMISSION_GRANTED)) {
            return null
        }
        Intent(ACTION).setComponent(component).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
    }.getOrNull()
}