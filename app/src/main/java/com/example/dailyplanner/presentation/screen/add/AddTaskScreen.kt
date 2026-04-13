package com.example.dailyplanner.presentation.screen.add

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTaskScreen(
    viewModel: AddTaskViewModel,
    onBackClick: () -> Unit,
    onTaskSaved: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(state.isSaved) {
        if (state.isSaved) onTaskSaved()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Новое дело") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) { Icon(Icons.Default.ArrowBack, "Назад") }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (state.errorMessage != null) {
                Text(text = state.errorMessage!!, color = MaterialTheme.colorScheme.error)
            }

            // Название
            OutlinedTextField(
                value = state.title,
                onValueChange = { viewModel.updateTitle(it) },
                label = { Text("Название дела*") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            // Выбор даты
            OutlinedTextField(
                value = state.date.format(DateTimeFormatter.ofPattern("dd.MM.yyyy")),
                onValueChange = {},
                label = { Text("Дата") },
                modifier = Modifier.fillMaxWidth().clickable {
                    DatePickerDialog(
                        context,
                        { _, year, month, day -> viewModel.updateDate(LocalDate.of(year, month + 1, day)) },
                        state.date.year, state.date.monthValue - 1, state.date.dayOfMonth
                    ).show()
                },
                enabled = false, // Запрещаем ввод с клавиатуры, только клик
                colors = OutlinedTextFieldDefaults.colors(disabledTextColor = MaterialTheme.colorScheme.onSurface)
            )

            // Выбор времени начала и конца
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedTextField(
                    value = state.timeStart.format(DateTimeFormatter.ofPattern("HH:mm")),
                    onValueChange = {},
                    label = { Text("Начало") },
                    modifier = Modifier.weight(1f).clickable {
                        TimePickerDialog(
                            context,
                            { _, hour, min -> viewModel.updateTimeStart(LocalTime.of(hour, min)) },
                            state.timeStart.hour, state.timeStart.minute, true
                        ).show()
                    },
                    enabled = false,
                    colors = OutlinedTextFieldDefaults.colors(disabledTextColor = MaterialTheme.colorScheme.onSurface)
                )

                OutlinedTextField(
                    value = state.timeEnd.format(DateTimeFormatter.ofPattern("HH:mm")),
                    onValueChange = {},
                    label = { Text("Окончание") },
                    modifier = Modifier.weight(1f).clickable {
                        TimePickerDialog(
                            context,
                            { _, hour, min -> viewModel.updateTimeEnd(LocalTime.of(hour, min)) },
                            state.timeEnd.hour, state.timeEnd.minute, true
                        ).show()
                    },
                    enabled = false,
                    colors = OutlinedTextFieldDefaults.colors(disabledTextColor = MaterialTheme.colorScheme.onSurface)
                )
            }

            // Описание
            OutlinedTextField(
                value = state.description,
                onValueChange = { viewModel.updateDescription(it) },
                label = { Text("Описание (необязательно)") },
                modifier = Modifier.fillMaxWidth().height(120.dp)
            )

            Spacer(modifier = Modifier.weight(1f))

            // Кнопка сохранения
            Button(
                onClick = { viewModel.saveTask() },
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text("Сохранить дело")
            }
        }
    }
}