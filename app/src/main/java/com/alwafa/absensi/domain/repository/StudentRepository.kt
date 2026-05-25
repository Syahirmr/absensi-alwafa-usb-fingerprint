package com.alwafa.absensi.domain.repository

import com.alwafa.absensi.domain.model.Student

interface StudentRepository {
    fun getStudents(): List<Student>
    fun getStudentById(id: String): Student?
    fun createStudent(student: Student): Student
    fun updateStudent(student: Student): Student
    fun deactivateStudent(id: String): Boolean
}
