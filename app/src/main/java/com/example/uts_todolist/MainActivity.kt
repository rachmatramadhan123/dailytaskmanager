package com.example.uts_todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.uts_todolist.ui.TaskScreen
import com.example.uts_todolist.ui.TaskViewModel
import com.example.uts_todolist.ui.theme.UTS_TodoListTheme

class MainActivity : ComponentActivity() {
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UTS_TodoListTheme {
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}
