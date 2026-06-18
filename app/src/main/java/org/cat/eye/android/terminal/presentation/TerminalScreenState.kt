package org.cat.eye.android.terminal.presentation

import org.cat.eye.android.terminal.data.Bar

sealed class TerminalScreenState {

    object Initial : TerminalScreenState()

    data class Content(val barList: List<Bar>) : TerminalScreenState()
}