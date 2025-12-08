package com.example.u3exam

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.u3exam.navigations.NavManager
import com.example.u3exam.ui.theme.U3ExamTheme // Asegúrate de que coincida con el nombre de tu tema
import com.example.u3exam.viewmodels.DisneyViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: DisneyViewModel by viewModels()
        setContent {
            U3ExamTheme {
                NavManager(viewModel)
            }
        }
    }
}