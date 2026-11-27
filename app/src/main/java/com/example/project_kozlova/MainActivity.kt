package com.example.project_kozlova

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.project_kozlova.data.AuthRequest
import com.example.project_kozlova.data.Recipe
import com.example.project_kozlova.data.TokenManager
import com.example.project_kozlova.ui.theme.RetrofitClient
import com.example.project_kozlova.viewModel.LoginViewModel
import com.example.project_kozlova.viewModel.PostViewModel
import com.example.project_kozlova.viewModel.RecipesViewModel
import com.example.project_kozlova.viewModel.TodoViewModel
import com.example.project_kozlova.viewModel.UserViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        //pr19:
        val tokenManager = TokenManager(applicationContext)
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

        }

    }
}

