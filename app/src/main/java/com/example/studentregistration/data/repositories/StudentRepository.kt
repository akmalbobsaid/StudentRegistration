package com.example.studentregistration.data.repositories

import com.example.studentregistration.data.dao.StudentDao
import com.example.studentregistration.data.entities.Student
import kotlinx.coroutines.flow.Flow

class StudentRepository(private val studentDao: StudentDao) {

    fun getAllStudents(): Flow<List<Student>> = studentDao.getAllStudents()

    fun searchStudents(query: String): Flow<List<Student>> = studentDao.searchStudents(query)

    suspend fun getStudentById(id: Int): Student? = studentDao.getStudentById(id)

    suspend fun insertStudent(student: Student) = studentDao.insertStudent(student)

    suspend fun updateStudent(student: Student) = studentDao.updateStudent(student)

    suspend fun deleteStudent(student: Student) = studentDao.deleteStudent(student)
}
