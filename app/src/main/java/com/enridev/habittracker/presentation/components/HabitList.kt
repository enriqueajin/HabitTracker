package com.enridev.habittracker.presentation.components

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.enridev.habittracker.presentation.model.HabitUiModel

@Composable
fun HabitList(
    habits: List<HabitUiModel>,
    onToggleCompletion: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        items(habits) { habit ->
            HabitItem(
                habit = habit,
                onToggleCompletion = onToggleCompletion
            )
        }
    }
} 