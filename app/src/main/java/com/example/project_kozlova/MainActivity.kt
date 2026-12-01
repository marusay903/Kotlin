package com.example.project_kozlova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.project_kozlova.data.AuthRequest
import com.example.project_kozlova.data.Recipe
import com.example.project_kozlova.data.TokenManager
import com.example.project_kozlova.ui.screens.TodoScreen
import com.example.project_kozlova.ui.theme.RetrofitClient

import com.example.project_kozlova.viewModel.LoginViewModel
import com.example.project_kozlova.viewModel.PostViewModel
import com.example.project_kozlova.viewModel.RecipesViewModel
import com.example.project_kozlova.viewModel.TodoViewModel
import com.example.project_kozlova.viewModel.UserViewModel
import com.example.project_kozlova.ui.theme.screen.LoginScreen
import com.example.project_kozlova.viewModel.EditTodoViewModel
import com.example.project_kozlova.ui.theme.screen.EditScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val tokenManager = TokenManager(applicationContext)

        val todoViewModel: TodoViewModel by viewModels {
            viewModelFactory {
                initializer { TodoViewModel(tokenManager) }
            }
        }
        val loginViewModel: LoginViewModel by viewModels {
            viewModelFactory {
                initializer { LoginViewModel(tokenManager, todoViewModel) }
            }
        }
        val editTodoViewModel: EditTodoViewModel by viewModels {
            viewModelFactory {
                initializer { EditTodoViewModel(tokenManager) }
            }
        }
        setContent {
            //pr19:
//            val todoViewModel: TodoViewModel by viewModels {
//                viewModelFactory {
//                    initializer {
//                        TodoViewModel(tokenManager)
//                    }
//                }
//            }
//            val loginViewModel: LoginViewModel by viewModels {
//                viewModelFactory {
//                    initializer {
//                        LoginViewModel(tokenManager, todoViewModel)
//                    }
//                }
//            }
//            val productsViewModel: ProductsViewModel = viewModel()
//            productsViewModel.fetchProduct()
            //val recipesViewModel: RecipesViewModel=viewModel()
            //val newRecipe= Recipe(
               // name = "Куриное филе в сливочно-чесночном соусе",
//                ingredients = listOf("Куриное филе","сливки","чеснок",
//                    "сливочное масло","растительное масло","твердый сыр",
//                    "соль","черный перец","итальянские травы"),
//                cookTimeMinutes = 25,
//                difficulty = "Easy"
           // )
            //recipesViewModel.addRecipes(newRecipe)
            //pr16:
           // val userViewModel: UserViewModel = viewModel()
           // userViewModel.updateUser(id = 15)
            //pr17:
//            val postViewModel: PostViewModel=viewModel()
//            postViewModel.deletePost(30)
           // pr18:
//              val loginViewModel: LoginViewModel= viewModel()
//              val authRequest= AuthRequest(identity = "admin@example.com", password = "123456789")
//             loginViewModel.login(authRequest)
            //pr19:
//            LaunchedEffect(Unit) {
//                val authRequest= AuthRequest(
//                    identity = "admin@example.com",
//                    password = "123456789"
//                )
//                loginViewModel.login(authRequest)
//            }
        //pr20:
//            val tokenManager = remember { TokenManager(applicationContext) }
//            val todoViewModel = remember { TodoViewModel(tokenManager) }
//            val loginViewModel = remember { LoginViewModel(tokenManager, todoViewModel) }
//            LaunchedEffect(Unit) {
//                loginViewModel.login(
//                    AuthRequest(
//                        identity = "admin@example.com",
//                        password = "123456789"
//                    )
//                )
//            }
            //TodoScreen(todoViewModel = todoViewModel)

            //pr21:
//            var isAuthorized by rememberSaveable { mutableStateOf(false) }
//
//            if (isAuthorized) {
//                TodoScreen(todoViewModel = todoViewModel)
//            } else {
//                LoginScreen(
//                    loginViewModel = loginViewModel,
//                    onLoginSuccess = { isAuthorized = true }
//                )
//            }
//        }
//pr21 + pr22:
        var isAuthorized by rememberSaveable { mutableStateOf(false) }
        var selectedTodoId by rememberSaveable { mutableStateOf<String?>(null) }

        when {
            !isAuthorized -> {
                LoginScreen(
                    loginViewModel = loginViewModel,
                    onLoginSuccess = { isAuthorized = true }
                )
            }
            selectedTodoId != null -> {
                EditScreen(
                    todoId = selectedTodoId!!,
                    editTodoViewModel = editTodoViewModel,
                    onNavigateBack = {
                        selectedTodoId = null
                        todoViewModel.getTodos()
                    }
                )
            }
            else -> {
                TodoScreen(
                    todoViewModel = todoViewModel,
                    onTodoClick = { todoId ->
                        selectedTodoId = todoId
                    }
                )
            }
        }
    }
    }
}

