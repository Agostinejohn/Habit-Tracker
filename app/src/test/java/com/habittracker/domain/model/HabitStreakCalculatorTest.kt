package com.habittracker.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class HabitStreakCalculatorTest {
    @Test
    fun longestStreakSkipsNonTargetDays() {
        val completedDates = setOf("2024-01-05", "2024-01-08", "2024-01-09")

        assertEquals(3, HabitStreakCalculator.longestStreak(completedDates, listOf(1, 2, 3, 4, 5)))
    }

    @Test
    fun longestStreakResetsOnMissedTargetDay() {
        val completedDates = setOf("2024-01-08", "2024-01-09", "2024-01-11", "2024-01-12")

        assertEquals(2, HabitStreakCalculator.longestStreak(completedDates, listOf(1, 2, 3, 4, 5)))
    }
}