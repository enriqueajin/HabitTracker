package com.enridev.habittracker.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.enridev.habittracker.presentation.model.DayUiModel
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun WeekCalendar(
    days: List<DayUiModel>,
    onDaySelected: (DayUiModel) -> Unit,
    modifier: Modifier = Modifier
) {
    val selectedDate = days.find { it.isSelected }?.date ?: LocalDate.now()
    
    InfiniteWeeklyCalendar(
        modifier = modifier,
        selectedDate = selectedDate,
        onDateSelected = { date ->
            // Find the day in our list or create a new one
            val day = days.find { it.date == date } ?: DayUiModel(date = date)
            onDaySelected(day)
        }
    )
}

@Composable
fun InfiniteWeeklyCalendar(
    modifier: Modifier = Modifier,
    selectedDate: LocalDate = LocalDate.now(),
    onDateSelected: (LocalDate) -> Unit
) {
    val totalWeeks = Int.MAX_VALUE // simulate "infinite"
    val today = LocalDate.now()
    val centerIndex = totalWeeks / 2 // Start in the middle
    val lazyListState = rememberLazyListState(initialFirstVisibleItemIndex = centerIndex)

    LazyRow(
        state = lazyListState,
        modifier = modifier,
        contentPadding = PaddingValues(horizontal = 16.dp)
    ) {
        items(totalWeeks) { index ->
            val weekStart = today.minusWeeks((centerIndex - index).toLong()).with(DayOfWeek.SUNDAY)
            WeeklyView(
                weekStart = weekStart,
                selectedDate = selectedDate,
                onDateSelected = onDateSelected
            )
        }
    }
}

@Composable
fun WeeklyView(
    weekStart: LocalDate,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier.padding(vertical = 16.dp)
    ) {
        for (i in 0 until 7) {
            val date = weekStart.plusDays(i.toLong())
            val isSelected = date == selectedDate
            val dayName = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
            val dayNumber = date.dayOfMonth

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable { onDateSelected(date) }
                    .padding(8.dp)
                    .background(
                        if (isSelected) Color(0xFFFF7043) else Color.Transparent,
                        shape = CircleShape
                    )
            ) {
                Text(text = dayName, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(
                    text = dayNumber.toString(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isSelected) Color.White else Color.Black
                )
            }
        }
    }
}