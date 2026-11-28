package com.example.project_kozlova.ui.theme.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.project_kozlova.R
import com.example.project_kozlova.data.Todo
import com.example.project_kozlova.ui.theme.component.TodoCard
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.tooling.preview.Preview


private val NunitoSans = FontFamily(
    Font(R.font.nunito_sans_extralight, FontWeight.SemiBold)
)

@Composable
fun TodoScreen(
    todos: List<Todo>,
    onCheckedChange: (Todo, Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2))
    ) {
        Text(
            text = "Todos",
            fontSize = 24.sp,
            fontFamily = NunitoSans,
            color = Color(0xFF242424),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            items(todos) { todo ->
                TodoCard(
                    title = todo.todo,
                    isChecked = todo.completed,
                    onCheckedChange = { newValue -> onCheckedChange(todo, newValue) }
                )
            }
        }
    }
}
@Preview(showBackground = true, backgroundColor = 0xFFF2F2F2, widthDp = 360, heightDp = 640)
@Composable
private fun TodoListScreenPreview() {
    TodoScreen(
        todos = listOf(
            Todo(id = "1", todo = "Sales", completed = true, created = "", updated = ""),
            Todo(id = "2", todo = "Buy milk", completed = false, created = "", updated = ""),
            Todo(id = "3", todo = "Call the bank", completed = false, created = "", updated = ""),
            Todo(id = "4", todo = "Buy groceries", completed = true, created = "", updated = "")
        ),
        onCheckedChange = { _, _ -> }
    )
}

