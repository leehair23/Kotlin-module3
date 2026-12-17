package com.example.module_practice_3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import com.example.module_practice_3.data.repository.TodoRepositoryImpl
import com.example.module_practice_3.domain.usecase.GetTodosUseCase
import com.example.module_practice_3.domain.usecase.ToggleTodoUseCase
import com.example.module_practice_3.navigation.TodoNavGraph
import com.example.module_practice_3.presentation.viewmodel.TodoViewModel
import com.example.module_practice_3.ui_practice1_to_practice6.components.demo.AdaptiveLayout
import com.example.module_practice_3.ui_practice1_to_practice6.theme.Module_practice_3Theme

class MainActivity : ComponentActivity() {
    /*companion object {
        private const val TAG = "MainActivityLifecycle"
    }*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repository = TodoRepositoryImpl(applicationContext)
        val viewModel = TodoViewModel(
            getTodosUseCase = GetTodosUseCase(repository),
            toggleTodoUseCase = ToggleTodoUseCase(repository)
        )

        setContent {
            Module_practice_3Theme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    TodoNavGraph(viewModel = viewModel)
                }
            }
        }
    }

    /*@OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")
        enableEdgeToEdge()
        setContent {
            Module_practice_3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LazyListScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                    CounterScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                    Box(modifier = Modifier.padding(innerPadding)) {
                        SimpleNavHost()
                    }
                }
            }
        }
        setContent {
            Module_practice_3Theme {
                val windowSizeClass = calculateWindowSizeClass(this)
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AdaptiveLayout(
                        windowWidthSizeClass = windowSizeClass.widthSizeClass,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }*/

    /*override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }*/

    /*override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }*/

    /*override fun onPause() {
        Log.d(TAG, "onPause")
        super.onPause()
    }*/

    /*override fun onStop() {
        Log.d(TAG, "onStop")
        super.onStop()
    }*/

    /*override fun onDestroy() {
        Log.d(TAG, "onDestroy")
        super.onDestroy()
    }*/
}
