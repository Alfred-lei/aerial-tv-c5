package app.orchard.tv.ui.home

import kotlin.math.roundToInt

/** Shelf geometry follows the exact same integer-pixel translation as the app tiles. */
internal fun shelfOffsetPx(scroll: Float, lift: Float): Int = -scroll.roundToInt() - lift.roundToInt()