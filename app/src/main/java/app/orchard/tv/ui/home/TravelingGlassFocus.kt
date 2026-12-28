package app.orchard.tv.ui.home

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntOffsetAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import app.orchard.tv.ui.theme.Motion
import kotlin.math.roundToInt

/** One glass lens travels between cards. The tiles animate their own zoom, but only one
 * highlight exists: fast remote repeats retarget it from its current position rather than restarting. */
@Composable
internal fun TravelingGlassFocus(
    target: IntOffset,
    width: Dp,
    height: Dp,
    lift: () -> Float,
    visible: Boolean,
    framed: Boolean,
) {
    val position by animateIntOffsetAsState(target, tween(230, easing = Motion.EaseOut), label = "glass-travel")
    val alpha by animateFloatAsState(if (visible) 1f else 0f, tween(140), label = "glass-visibility")
    // Exactly the same 15% zoom as the focused tile; position is relative to its resting bounds.
    val zoom = 1.15f
    val extra = if (framed) 2.dp else 0.dp
    val w = width * zoom + extra * 2
    val h = height * zoom + extra * 2
    Canvas(Modifier.offset {
        IntOffset(position.x - ((w - width).toPx() / 2f).roundToInt(),
            position.y - ((h - height).toPx() / 2f).roundToInt() - lift().roundToInt())
    }.size(w, h).graphicsLayer { this.alpha = alpha }) {
        val inset = if (framed) 2.dp.toPx() else 0f
        val top = Offset(inset, inset)
        val body = Size(size.width - 2 * inset, size.height - 2 * inset)
        val corner = CornerRadius(12.dp.toPx() * zoom)
        val shine = Brush.linearGradient(0f to Color.White.copy(alpha = 0.42f), 0.32f to Color.White.copy(alpha = 0.16f), 0.55f to Color.Transparent, 1f to Color.White.copy(alpha = 0.20f), start = Offset.Zero, end = Offset(size.width, size.height))
        drawRoundRect(shine, top, body, corner)
        val rim = Brush.linearGradient(listOf(Color.White.copy(alpha = 0.95f), Color.White.copy(alpha = 0.40f), Color.White.copy(alpha = 0.84f)), start = Offset.Zero, end = Offset(size.width, size.height))
        val stroke = 1.1.dp.toPx()
        drawRoundRect(rim, top + Offset(stroke, stroke), Size(body.width - 2*stroke, body.height - 2*stroke), CornerRadius(corner.x-stroke), style = Stroke(stroke))
        if (framed) drawRoundRect(Color.White.copy(alpha = 0.88f), Offset(stroke/2, stroke/2), Size(size.width-stroke, size.height-stroke), CornerRadius(corner.x+inset), style = Stroke(1.8.dp.toPx()))
    }
}