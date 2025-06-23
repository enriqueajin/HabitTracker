package com.enridev.habittracker.presentation.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.lifecycle.ViewModel
import com.enridev.habittracker.presentation.model.DayUiModel
import com.enridev.habittracker.presentation.model.HabitUiModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.time.LocalDate
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    init {
        loadInitialData()
    }

    private fun loadInitialData() {
        val today = LocalDate.now()
        val days = generateWeekDays(today)
        val habits = generateSampleHabits(today)

        _uiState.update { currentState ->
            currentState.copy(
                days = days,
                habits = habits,
                selectedDate = today
            )
        }
    }

    private fun generateWeekDays(centerDate: LocalDate): List<DayUiModel> {
        val today = LocalDate.now()
        return (-3..3).map { dayOffset ->
            val date = centerDate.plusDays(dayOffset.toLong())
            DayUiModel(
                date = date,
                isSelected = date == today
            )
        }
    }

    private fun generateSampleHabits(date: LocalDate): List<HabitUiModel> {
        return listOf(
            HabitUiModel(
                id = 1,
                title = "Have a walk",
                icon = Icons.Filled.Person,
                color = 0xFF3B82F6.toInt(),
                description = "",
                isCompleted = false
            ),
            HabitUiModel(
                id = 2,
                title = "Eat healthily",
                icon = Icons.Default.Favorite,
                color = 0xFFF59E0B.toInt(),
                description = "",
                isCompleted = false
            ),
            HabitUiModel(
                id = 3,
                title = "Back exercises",
                icon = Icons.Default.Build,
                color = 0xFF8B5CF6.toInt(),
                description = "",
                isCompleted = false
            ),
            HabitUiModel(
                id = 4,
                title = "No porn",
                icon = Icons.Default.Delete,
                color = 0xFFEF4444.toInt(),
                description = "Stay Strong",
                isCompleted = false
            )
        )
    }

    fun selectDate(date: LocalDate) {
        _uiState.update { currentState ->
            val updatedDays = currentState.days.map { day ->
                day.copy(isSelected = day.date == date)
            }
            
            // If the selected date is not in our current list, add it
            val hasSelectedDate = updatedDays.any { it.isSelected }
            val finalDays = if (!hasSelectedDate) {
                updatedDays + DayUiModel(date = date, isSelected = true)
            } else {
                updatedDays
            }
            
            currentState.copy(
                days = finalDays,
                selectedDate = date
            )
        }
    }

    fun navigateWeek(forward: Boolean) {
        val currentSelectedDate = _uiState.value.selectedDate
        val newCenterDate = if (forward) {
            currentSelectedDate.plusDays(7)
        } else {
            currentSelectedDate.minusDays(7)
        }
        
        val newDays = generateWeekDays(newCenterDate)
        
        _uiState.update { currentState ->
            currentState.copy(
                days = newDays,
                selectedDate = newCenterDate
            )
        }
    }

    fun toggleHabitCompletion(habitId: Long) {
        _uiState.update { currentState ->
            val updatedHabits = currentState.habits.map { habit ->
                if (habit.id == habitId) {
                    habit.copy(isCompleted = !habit.isCompleted)
                } else {
                    habit
                }
            }
            
            currentState.copy(habits = updatedHabits)
        }
    }
}

data class MainUiState(
    val days: List<DayUiModel> = emptyList(),
    val habits: List<HabitUiModel> = emptyList(),
    val selectedDate: LocalDate = LocalDate.now(),
    val isLoading: Boolean = false
) 