package com.enridev.habittracker.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.enridev.habittracker.presentation.model.DayUiModel
import kotlinx.coroutines.launch
import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.TextStyle
import java.time.temporal.ChronoUnit
import java.time.temporal.TemporalAdjusters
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
    val today = LocalDate.now()
    val initialPage = 500 // Start in the middle of a large range
    val pagerState = rememberPagerState(initialPage = initialPage) { 1000 }
    
    // Only set the initial page on first composition, not when selectedDate changes
    LaunchedEffect(Unit) {
        // Find the previous Monday for today and selected date
        val todayMonday = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        val selectedMonday = selectedDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
        
        // Calculate weeks difference
        val weeksDiff = ChronoUnit.WEEKS.between(todayMonday, selectedMonday).toInt()
        val targetPage = initialPage + weeksDiff
        
        if (pagerState.currentPage != targetPage) {
            pagerState.scrollToPage(targetPage)
        }
    }

    HorizontalPager(
        state = pagerState,
        modifier = modifier.fillMaxWidth()
    ) { page ->
        val weekOffset = page - initialPage
        val weekStart = today.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY))
            .plusWeeks(weekOffset.toLong())
        
        WeeklyView(
            weekStart = weekStart,
            selectedDate = selectedDate,
            onDateSelected = onDateSelected
        )
    }
}

@Composable
fun WeeklyView(
    weekStart: LocalDate,
    selectedDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit
) {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp)
    ) {
        for (i in 0 until 7) {
            val date = weekStart.plusDays(i.toLong())
            val isSelected = date == selectedDate
            val dayName = date.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale.getDefault())
            val dayNumber = date.dayOfMonth

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .weight(1f)
                    .clickable { onDateSelected(date) }
                    .background(
                        if (isSelected) Color(0xFFFFB66D) else Color.Transparent,
                        shape = RoundedCornerShape(40)
                    )
                    .padding(if (isSelected) 12.dp else 8.dp)
            ) {
                Text(text = dayName, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Text(
                    text = dayNumber.toString(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun WeeklyViewPreview() {
    WeeklyView(
        weekStart = LocalDate.now().with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY)),
        selectedDate = LocalDate.now(),
        onDateSelected = {}
    )
}
