package com.example.studentregistration

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.studentregistration.data.AppDatabase
import com.example.studentregistration.data.repositories.StudentRepository
import com.example.studentregistration.ui.screens.StudentNavGraph
import com.example.studentregistration.ui.theme.StudentRegistrationTheme
import com.example.studentregistration.viewmodels.StudentViewModel
import com.example.studentregistration.viewmodels.StudentViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: StudentViewModel by viewModels {
        val database = AppDatabase.getDatabase(applicationContext)
        StudentViewModelFactory(StudentRepository(database.studentDao()))
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentRegistrationTheme {
                StudentNavGraph(viewModel = viewModel)
            }
        }
    }
}
