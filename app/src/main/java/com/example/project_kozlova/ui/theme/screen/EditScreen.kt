package com.example.project_kozlova.ui.theme.screen
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.project_kozlova.ui.theme.PrimaryBlack
import com.example.project_kozlova.ui.theme.component.SignInSignUpButton
import com.example.project_kozlova.ui.theme.component.TodoActive
import com.example.project_kozlova.viewModel.EditTodoViewModel
@Composable
fun EditScreen(
    todoId: String,
    editTodoViewModel: EditTodoViewModel,
    onNavigateBack: () -> Unit = {}
) {
    val loadedTodo by editTodoViewModel.todo.collectAsStateWithLifecycle()
    val isSaved by editTodoViewModel.isSaved.collectAsStateWithLifecycle()
    val errorMessage by editTodoViewModel.errorMessage.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(todoId) {
        editTodoViewModel.loadTodoById(todoId)
    }

    LaunchedEffect(isSaved) {
        if (isSaved) {
            editTodoViewModel.resetStates()
            onNavigateBack()
        }
    }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            editTodoViewModel.resetStates()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 25.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        if (loadedTodo == null) {
            CircularProgressIndicator(color = PrimaryBlack)
        } else {
            TodoActive(
                value = loadedTodo!!.todo,
                onValueChange = { editTodoViewModel.changeTodo(loadedTodo!!.copy(todo = it)) },
                checked = loadedTodo!!.completed,
                onCheckedChange = { editTodoViewModel.changeTodo(loadedTodo!!.copy(completed = it)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            SignInSignUpButton(
                text = "Save",
                onClick = {
                    if (loadedTodo!!.todo.isBlank()) {
                        Toast.makeText(context, "Введите текст задачи", Toast.LENGTH_SHORT).show()
                    } else {
                        editTodoViewModel.saveTodo()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}