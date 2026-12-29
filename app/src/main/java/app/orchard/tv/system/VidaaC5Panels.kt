package app.orchard.tv.system

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.pm.ApplicationInfo
import android.content.pm.PackageManager
import android.os.Build

/** C5's original, exported shortcuts. Never changes picture/sound values or sends
 * the protected speech-control broadcast. The original settings UI owns adjustments. */
internal object VidaaC5Panels {
    private const val SETTINGS = "com.android.tv.settings"
    private const val ACTION = "com.hisense.tv.launch_settings_third"
    private val receiver = ComponentName(SETTINGS, "com.hisense.systemsettings.LaunchSettingsReceiver")

    enum class Panel(val id: Int) { Picture(11), Sound(21) }

    fun isC5(board: String = Build.BOARD, model: String = Build.MODEL): Boolean =
        board == "LASER_MICRO_L7S_3G" && model == "VIDAA_TV"

    private fun permitted(context: Context, permission: String?): Boolean =
        permission.isNullOrEmpty() || context.packageManager.checkPermission(permission, context.packageName) == PackageManager.PERMISSION_GRANTED

    private fun systemApp(info: ApplicationInfo): Boolean =
        info.enabled && info.flags and (ApplicationInfo.FLAG_SYSTEM or ApplicationInfo.FLAG_UPDATED_SYSTEM_APP) != 0

    fun supportsModes(context: Context): Boolean = isC5() && runCatching {
        val info = context.packageManager.getReceiverInfo(receiver, 0)
        info.exported && info.enabled && systemApp(info.applicationInfo) && permitted(context, info.permission)
    }.getOrDefault(false)

    internal fun modeIntent(panel: Panel) = Intent(ACTION).setComponent(receiver)
        .putExtra("third_extra", panel.id)
        .addFlags(Intent.FLAG_RECEIVER_FOREGROUND)

    fun openMode(context: Context, panel: Panel): Boolean =
        supportsModes(context) && runCatching { context.sendBroadcast(modeIntent(panel)) }.isSuccess
}
