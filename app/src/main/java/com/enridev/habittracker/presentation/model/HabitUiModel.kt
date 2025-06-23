package com.enridev.habittracker.presentation.model

import androidx.compose.ui.graphics.vector.ImageVector
import java.time.LocalDate

data class HabitUiModel(
    val id: Long,
    val title: String,
    val icon: ImageVector,
    val color: Int,
    val description: String,
    val isCompleted: Boolean,
    val completionStatus: String = if (isCompleted) "Completed" else "Not completed"
)

data class DayUiModel(
    val date: LocalDate,
    val isSelected: Boolean = false
) 