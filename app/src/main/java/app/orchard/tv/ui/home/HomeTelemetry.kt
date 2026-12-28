package app.orchard.tv.ui.home

import android.app.ActivityManager
import android.content.Context
import android.net.TrafficStats
import android.os.SystemClock
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import app.orchard.tv.R
import app.orchard.tv.settings.AerialSettings
import app.orchard.tv.ui.theme.Type
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.math.roundToInt

internal fun memoryPercent(total: Long, available: Long): Int? =
    if (total <= 0 || available < 0) null else ((1.0 - available.coerceAtMost(total).toDouble() / total) * 100).roundToInt()

internal fun rateBytes(before: Long, after: Long, elapsedMs: Long): Double? =
    if (before < 0 || after < before || elapsedMs <= 0) null else (after - before).toDouble() * 1000.0 / elapsedMs

private fun readableRate(bytes: Double?): String =
    when {
        bytes == null -> "—"
        bytes >= 1024 * 1024 -> String.format(Locale.ROOT, "%.1f MB/s", bytes / (1024 * 1024))
        bytes >= 1024 -> String.format(Locale.ROOT, "%.1fK/s", bytes / 1024)
        else -> String.format(Locale.ROOT, "%.0fB/s", bytes)
    }

private data class Snapshot(val ram: Pair<Long, Long>? = null, val rx: Double? = null, val tx: Double? = null)

@Composable
internal fun HomeTelemetry(visible: Boolean, modifier: Modifier = Modifier) {
    val memory = AerialSettings.showHomeMemory
    val speed = AerialSettings.showHomeSpeed
    if (!visible || (!memory && !speed)) return
    val context = LocalContext.current.applicationContext
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    val sample by produceState(Snapshot(), context, lifecycle, memory, speed) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            var lastTime = SystemClock.elapsedRealtime()
            var lastRx = if (speed) TrafficStats.getTotalRxBytes() else -1L
            var lastTx = if (speed) TrafficStats.getTotalTxBytes() else -1L
            while (true) {
                val now = SystemClock.elapsedRealtime()
                val rx = if (speed) TrafficStats.getTotalRxBytes() else -1L
                val tx = if (speed) TrafficStats.getTotalTxBytes() else -1L
                val ram = if (memory) withContext(Dispatchers.IO) {
                    runCatching {
                        val am = context.getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager
                        val info = ActivityManager.MemoryInfo()
                        am.getMemoryInfo(info)
                        info.totalMem to info.availMem
                    }.getOrNull()
                } else null
                value = Snapshot(ram, rateBytes(lastRx, rx, now - lastTime), rateBytes(lastTx, tx, now - lastTime))
                lastTime = now
                lastRx = rx
                lastTx = tx
                delay(3000)
            }
        }
    }
    val style = Type.Caption.copy(fontSize = 9.sp, color = Color.White.copy(alpha = 0.72f), shadow = Shadow(Color.Black.copy(alpha = 0.16f), blurRadius = 2f))
    val chip = Modifier.background(Color.Black.copy(alpha = 0.025f), RoundedCornerShape(50)).padding(horizontal = 7.dp, vertical = 2.dp)
    Row(modifier, verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        if (speed) BasicText("\u2191 " + readableRate(sample.tx) + "  \u2193 " + readableRate(sample.rx), style = style, modifier = chip)
        if (memory) {
            val ram = sample.ram
            val label = when (AerialSettings.memoryMode) {
                1 -> stringResource(R.string.c5_ram_used, ram?.let { ((it.first - it.second).coerceAtLeast(0) / 1048576L).toString() } ?: "—")
                2 -> stringResource(R.string.c5_ram_percent, ram?.let { memoryPercent(it.first, it.second)?.toString() } ?: "—")
                else -> stringResource(R.string.c5_ram_free, ram?.let { (it.second.coerceAtLeast(0) / 1048576L).toString() } ?: "—")
            }
            BasicText(label, style = style, modifier = chip)
        }
    }
}
