package com.enridev.habittracker.domain.model

import java.time.LocalDate

data class Habit(
    val id: Long = 0,
    val title: String,
    val iconId: Int,
    val color: Int,
    val description: String = ""
)

data class HabitCompletion(
    val id: Long = 0,
    val habitId: Long,
    val date: LocalDate,
    val isCompleted: Boolean = false
) 