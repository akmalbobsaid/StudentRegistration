package com.example.studentregistration.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.studentregistration.data.entities.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    @Query("SELECT * FROM students ORDER BY name ASC")
    fun getAllStudents(): Flow<List<Student>>

    @Query(
        "SELECT * FROM students WHERE " +
        "name LIKE '%' || :query || '%' OR " +
        "studentId LIKE '%' || :query || '%' OR " +
        "email LIKE '%' || :query || '%' OR " +
        "major LIKE '%' || :query || '%' " +
        "ORDER BY name ASC"
    )
    fun searchStudents(query: String): Flow<List<Student>>

    @Query("SELECT * FROM students WHERE id = :id")
    suspend fun getStudentById(id: Int): Student?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertStudent(student: Student)

    @Update
    suspend fun updateStudent(student: Student)

    @Delete
    suspend fun deleteStudent(student: Student)
}
