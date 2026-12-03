package com.habittracker.domain.model

import java.time.LocalDate
import java.time.format.DateTimeFormatter

object HabitStreakCalculator {
    fun longestStreak(completedDates: Set<String>, targetDays: List<Int>): Int {
        val dates = completedDates.map { LocalDate.parse(it, DateTimeFormatter.ISO_LOCAL_DATE) }.toSet()
        if (dates.isEmpty()) return 0

        var date = dates.minOrNull()!!
        val lastDate = dates.maxOrNull()!!
        var current = 0
        var longest = 0

        while (!date.isAfter(lastDate)) {
            if (targetDays.isEmpty() || date.dayOfWeek.value in targetDays) {
                if (date in dates) {
                    current++
                    longest = maxOf(longest, current)
                } else {
                    current = 0
                }
            }
            date = date.plusDays(1)
        }

        return longest
    }
}