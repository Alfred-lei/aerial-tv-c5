package app.orchard.tv.system

import android.app.ActivityManager
import android.content.Context
import java.io.File
import kotlin.math.roundToInt

/** Aggregate Linux CPU counters (not the launcher's own CPU usage). */
internal data class CpuTicks(val busy: Long, val idle: Long) {
    companion object {
        fun parse(line: String): CpuTicks? {
            val parts = line.trim().split(Regex("\\s+"))
            if (parts.firstOrNull() != "cpu" || parts.size < 5) return null
            val ticks = parts.drop(1).take(8).map { it.toLongOrNull() ?: return null }
            if (ticks.any { it < 0 }) return null
            // guest and guest_nice are already included in user/nice; exclude to avoid double counting.
            val idle = ticks[3] + (ticks.getOrNull(4) ?: 0L)
            return CpuTicks(ticks.sum() - idle, idle)
        }
        fun read(): CpuTicks? = runCatching { File("/proc/stat").bufferedReader().use { parse(it.readLine() ?: "") } }.getOrNull()
    }
    fun percentSince(previous: CpuTicks?): Int? {
        previous ?: return null
        val work = busy - previous.busy
        val rest = idle - previous.idle
        if (work < 0 || rest < 0 || work + rest <= 0) return null
        return (100.0 * work / (work + rest)).roundToInt().coerceIn(0, 100)
    }
}

internal fun systemMemoryPercent(context: Context): Int? = runCatching {
    val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
    val info = ActivityManager.MemoryInfo().also(am::getMemoryInfo)
    if (info.totalMem <= 0 || info.availMem < 0) null
    else ((1 - info.availMem.coerceAtMost(info.totalMem).toDouble() / info.totalMem) * 100).roundToInt()
}.getOrNull()