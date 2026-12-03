package com.example.project_kozlova.ui.theme.screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.ui.theme.viewModule.EditTodoViewModel
import com.example.project_kozlova.ui.theme.PrimaryBlack
import com.example.project_kozlova.ui.theme.component.SignInSignUpButton
import com.example.project_kozlova.ui.theme.component.TodoActive


@Composable
fun EditScreen(
    todoId: String,
    onNavigateBack: () -> Unit = {},
    reviewViewModel: EditTodoViewModel = viewModel(),
    modifier: Modifier = Modifier
) {
    val loadedTodo by reviewViewModel.todo.collectAsStateWithLifecycle()
    val isSaved by reviewViewModel.isSaved.collectAsStateWithLifecycle()
    val errorMessage by reviewViewModel.errorMessage.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(todoId) {
        reviewViewModel.loadTodoById(todoId)
    }

    LaunchedEffect(isSaved) {
        if (isSaved) {
            reviewViewModel.resetStates()
            onNavigateBack()
        }
    }

    LaunchedEffect(errorMessage) {
        errorMessage?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
            reviewViewModel.resetStates()
        }
    }

    Column(
        modifier = modifier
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
                onValueChange = { reviewViewModel.changeTodo(loadedTodo!!.copy(todo = it))},
                checked = loadedTodo!!.completed,
                onCheckedChange = { reviewViewModel.changeTodo(loadedTodo!!.copy(completed = it)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            SignInSignUpButton(
                text = "Save",
                onClick = {
                    if (loadedTodo!!.todo.isBlank()) {
                        Toast.makeText(context, "Введите текст задачи", Toast.LENGTH_SHORT).show()
                    } else {
                        reviewViewModel.saveTodo()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun EditScreenPreview() {
    EditScreen(todoId = "1")
}