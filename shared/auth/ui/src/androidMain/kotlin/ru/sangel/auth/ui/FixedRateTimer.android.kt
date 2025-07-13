package ru.sangel.auth.ui

import java.util.Timer
import kotlin.concurrent.fixedRateTimer

actual fun timer(period: Long, action: () -> Boolean) {
    fixedRateTimer(period = period) {
        val needToContinue = action()
        if (!needToContinue) {
            cancel()
        }
    }
}
