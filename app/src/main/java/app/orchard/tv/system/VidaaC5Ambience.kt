package app.orchard.tv.system

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.provider.Settings
import android.util.Log

/** C5 JUOS Q1024: vendor auto ambience excludes third-party Home activities by default.
 * Follow the original settings and open its exported UI only while Aerial is foreground.
 * No system settings, permissions, package state or firmware files are changed. */
internal object VidaaC5Ambience {
    private const val PACKAGE = "com.vt.ambiencelife"
    private const val ACTION = "com.vt.ambiencelife.DREAM_START"
    private val activity = ComponentName(PACKAGE, "$PACKAGE.MainActivity")

    fun isSupportedDevice() = VidaaC5Panels.isC5()

    internal fun configuredDelayMs(enabled: Int, minutes: Int): Long? =
        if (enabled == 1 && minutes in 1..1440) minutes * 60_000L else null

    private fun available(context: Context): Boolean = isSupportedDevice() && runCatching {
        val pm = context.packageManager
        val info = pm.getActivityInfo(activity, 0)
        info.exported && info.enabled && info.applicationInfo.enabled &&
            info.applicationInfo.flags and (ApplicationInfo.FLAG_SYSTEM or ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) != 0 &&
            (info.permission.isNullOrEmpty() || pm.checkPermission(info.permission, context.packageName) == PackageManager.PERMISSION_GRANTED)
    }.getOrDefault(false)

    fun delayMs(context: Context): Long? {
        if (!available(context)) return null
        return runCatching {
            val resolver = context.contentResolver
            configuredDelayMs(Settings.System.getInt(resolver, "ambience_switch", 0),
                Settings.System.getInt(resolver, "ambience_start_time", 2))
        }.getOrNull()
    }

    internal fun intent() = Intent(ACTION).setComponent(activity).setPackage(PACKAGE)
        .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)

    fun open(context: Context): Boolean = delayMs(context) != null && runCatching {
        context.startActivity(intent())
    }.onFailure { Log.w("AerialAmbience", "Could not open native ambience", it) }.isSuccess
}