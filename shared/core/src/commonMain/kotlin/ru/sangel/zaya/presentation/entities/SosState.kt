package ru.sangel.zaya.presentation.entities

import kotlin.time.Duration.Companion.seconds

sealed class SosState {

    data object Idle : SosState()

    class CancelWait(val countdownSec: Int) : SosState()

    class FindSavers(val countdownSec: Int) : SosState()

    class SaversFounded(val countdownSec: Int) : SosState()

    fun getTime(): String? {
        val time = when (this) {
            is CancelWait -> countdownSec
            is FindSavers -> countdownSec
            Idle -> null
            is SaversFounded -> countdownSec
        } ?: return null
        val minutes =
            if (time.seconds.inWholeMinutes < 10) "0${time.seconds.inWholeMinutes}" else time.seconds.inWholeMinutes.toString()
        val seconds =
            if (time % 60 < 10) "0${time % 60}" else (time % 60).toString()

        return "$minutes:$seconds"
    }
}
