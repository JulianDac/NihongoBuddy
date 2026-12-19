package com.nihongobuddy.app.domain

import java.util.concurrent.TimeUnit

/**
 * Simple Leitner-box spaced repetition interval calculator.
 */
object SrsScheduler {
    private val intervalsHours = listOf(
        1L,     // Box 0 (missed / new)
        4L,     // Box 1
        12L,    // Box 2
        24L,    // Box 3 (1 day)
        72L,    // Box 4 (3 days)
        168L,   // Box 5 (1 week)
        336L,   // Box 6 (2 weeks)
        720L    // Box 7 (30 days)
    )

    data class Result(
        val nextBoxLevel: Int,
        val nextReviewAt: Long
    )

    fun calculate(currentBox: Int, wasCorrect: Boolean, now: Long = System.currentTimeMillis()): Result {
        val nextBox = if (wasCorrect) {
            (currentBox + 1).coerceAtMost(intervalsHours.lastIndex)
        } else {
            0
        }
        val delayMs = TimeUnit.HOURS.toMillis(intervalsHours[nextBox])
        return Result(
            nextBoxLevel = nextBox,
            nextReviewAt = now + delayMs
        )
    }

    fun formatBoxLabel(boxLevel: Int): String {
        val hours = intervalsHours.getOrElse(boxLevel) { intervalsHours.last() }
        return when {
            hours < 24 -> "Box $boxLevel · ${hours}h"
            else -> "Box $boxLevel · ${hours / 24}d"
        }
    }
}
