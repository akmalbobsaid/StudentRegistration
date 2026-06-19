package com.example.studentregistration.ui.screens

import android.util.Patterns
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.studentregistration.data.entities.Student
import com.example.studentregistration.viewmodels.StudentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentFormScreen(
    viewModel: StudentViewModel,
    studentId: Int?,
    onNavigateBack: () -> Unit
) {
    val isEditMode = studentId != null

    var name by remember { mutableStateOf("") }
    var nrp by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var major by remember { mutableStateOf("") }
    var gpa by remember { mutableStateOf("") }

    var nameTouched by remember { mutableStateOf(false) }
    var nrpTouched by remember { mutableStateOf(false) }
    var emailTouched by remember { mutableStateOf(false) }
    var majorTouched by remember { mutableStateOf(false) }
    var gpaTouched by remember { mutableStateOf(false) }

    val nameError = if (nameTouched && name.isBlank()) "Name is required" else null
    val nrpError = if (nrpTouched && nrp.isBlank()) "Student ID is required" else null
    val emailError = when {
        emailTouched && email.isBlank() -> "Email is required"
        emailTouched && !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Invalid email format"
        else -> null
    }
    val majorError = if (majorTouched && major.isBlank()) "Major is required" else null
    val gpaError = when {
        gpaTouched && gpa.isBlank() -> "GPA is required"
        gpaTouched && gpa.toDoubleOrNull() == null -> "GPA must be a number"
        gpaTouched && (gpa.toDoubleOrNull() ?: -1.0) !in 0.0..4.0 -> "GPA must be between 0.0 and 4.0"
        else -> null
    }

    val isFormValid = name.isNotBlank()
        && nrp.isNotBlank()
        && email.isNotBlank() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
        && major.isNotBlank()
        && gpa.toDoubleOrNull()?.let { it in 0.0..4.0 } == true

    LaunchedEffect(studentId) {
        if (isEditMode && studentId != null) {
            viewModel.getStudentById(studentId)?.let { student ->
                name = student.name
                nrp = student.studentId
                email = student.email
                major = student.major
                gpa = student.gpa.toString()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isEditMode) "Edit Student" else "Add Student") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = name,
                onValueChange = { name = it; nameTouched = true },
                label = { Text("Full Name") },
                modifier = Modifier.fillMaxWidth(),
                isError = nameError != null,
                supportingText = nameError?.let { msg -> { Text(msg) } },
                singleLine = true
            )

            OutlinedTextField(
                value = nrp,
                onValueChange = { nrp = it; nrpTouched = true },
                label = { Text("Student ID / NRP") },
                modifier = Modifier.fillMaxWidth(),
                isError = nrpError != null,
                supportingText = nrpError?.let { msg -> { Text(msg) } },
                singleLine = true
            )

            OutlinedTextField(
                value = email,
                onValueChange = { email = it; emailTouched = true },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                isError = emailError != null,
                supportingText = emailError?.let { msg -> { Text(msg) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true
            )

            OutlinedTextField(
                value = major,
                onValueChange = { major = it; majorTouched = true },
                label = { Text("Major") },
                modifier = Modifier.fillMaxWidth(),
                isError = majorError != null,
                supportingText = majorError?.let { msg -> { Text(msg) } },
                singleLine = true
            )

            OutlinedTextField(
                value = gpa,
                onValueChange = { gpa = it; gpaTouched = true },
                label = { Text("GPA (0.0 – 4.0)") },
                modifier = Modifier.fillMaxWidth(),
                isError = gpaError != null,
                supportingText = gpaError?.let { msg -> { Text(msg) } },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = {
                    nameTouched = true
                    nrpTouched = true
                    emailTouched = true
                    majorTouched = true
                    gpaTouched = true
                    if (isFormValid) {
                        val student = Student(
                            id = if (isEditMode) studentId!! else 0,
                            name = name.trim(),
                            studentId = nrp.trim(),
                            email = email.trim(),
                            major = major.trim(),
                            gpa = gpa.toDouble()
                        )
                        if (isEditMode) viewModel.updateStudent(student)
                        else viewModel.addStudent(student)
                        onNavigateBack()
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = isFormValid
            ) {
                Text(if (isEditMode) "Update Student" else "Save Student")
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
