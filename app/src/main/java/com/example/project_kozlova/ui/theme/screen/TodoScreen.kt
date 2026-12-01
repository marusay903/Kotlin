package com.example.project_kozlova.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.ui.theme.component.TodoCard
import com.example.project_kozlova.viewModel.TodoViewModel

@Composable
fun TodoScreen(
    todoViewModel: TodoViewModel,
    onTodoClick: (String) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val todos by todoViewModel.todos.collectAsState()

    LaunchedEffect(Unit) {
        todoViewModel.getTodos()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFFAFAFA))
            .statusBarsPadding()
        //
    ) {
        if (todos.isEmpty()) {
            Text(
                text = "Список задач пуст",
                color = Color(0xFF8A959E),
                modifier = Modifier.align(Alignment.Center)
            )
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    horizontal = 20.dp,
                    vertical = 16.dp
                ),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    items = todos,
                    key = { it.id ?: it.hashCode() }
                ) { item ->
                    TodoCard(
                        todo = item,
                        onCheckedChange = { isChecked ->
                            todoViewModel.onCheckedChange(item, isChecked)
                        },
                        onClick = {
                            if (!item.id.isNullOrBlank()) {
                                onTodoClick(item.id)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun TodoScreenPreview() {
    val sampleTodos = listOf(
        Todo(id = "1", todo = "Sales", completed = true),
        Todo(id = "2", todo = "New arrivals", completed = false),
        Todo(id = "3", todo = "Delivery status changes", completed = true),
        Todo(id = "4", todo = "Order updates", completed = false),
        Todo(id = "5", todo = "Weekly newsletter", completed = false),
        Todo(id = "6", todo = "Special discounts", completed = true),
        Todo(id = "7", todo = "Back in stock alerts", completed = false),
        Todo(id = "8", todo = "Payment reminders", completed = true),
        Todo(id = "9", todo = "Account security updates", completed = true),
        Todo(id = "10", todo = "Review requests", completed = false),
        Todo(id = "11", todo = "Loyalty points balance", completed = true),
        Todo(id = "12", todo = "Seasonal promotions", completed = false),
        Todo(id = "13", todo = "Courier arrival notice", completed = true),
        Todo(id = "14", todo = "Wishlist price drops", completed = false),
        Todo(id = "15", todo = "Support ticket replies", completed = true)
    )
    val previewViewModel = remember {
        TodoViewModel(initialTodos = sampleTodos)
    }

    TodoScreen(todoViewModel = previewViewModel)
}
