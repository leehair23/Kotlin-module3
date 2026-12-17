package com.example.module_practice_3.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.module_practice_3.presentation.ui.screen.TodoDetailScreen
import com.example.module_practice_3.presentation.ui.screen.TodoListScreen
import com.example.module_practice_3.presentation.viewmodel.TodoViewModel

object TodoRoutes {
    const val LIST = "todo_list"
    const val DETAIL = "todo_detail/{id}"
    fun detail(id: Int) = "todo_detail/$id"
}

@Composable
fun TodoNavGraph(viewModel: TodoViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = TodoRoutes.LIST
    ) {
        composable(TodoRoutes.LIST) {
            TodoListScreen(
                viewModel = viewModel,
                onItemClick = { id ->
                    navController.navigate(TodoRoutes.detail(id))
                }
            )
        }
        composable(
            route = TodoRoutes.DETAIL,
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: -1
            val item = viewModel.getTodoById(id)
            TodoDetailScreen(
                item = item,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
