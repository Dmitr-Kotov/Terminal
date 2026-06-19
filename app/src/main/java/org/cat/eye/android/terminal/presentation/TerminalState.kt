package org.cat.eye.android.terminal.presentation

import android.os.Parcelable
import kotlinx.parcelize.Parcelize
import org.cat.eye.android.terminal.data.Bar
import kotlin.math.roundToInt

@Parcelize
data class TerminalState(
    val bars: List<Bar>,
    val visibleBarsCount: Int = 100,
    val scrolledBy: Float = 0f,
    val barWidth: Float = 1f,
): Parcelable {

    val visibleBars: List<Bar>
        get() {
            val startIndex = (scrolledBy / barWidth).roundToInt().coerceAtLeast(0)
            val endIndex = (startIndex + visibleBarsCount).coerceAtMost(bars.size)
            return bars.subList(startIndex, endIndex)
        }
}