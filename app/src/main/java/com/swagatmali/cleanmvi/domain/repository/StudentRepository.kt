package com.swagatmali.cleanmvi.domain.repository

import com.swagatmali.cleanmvi.domain.model.Student

interface StudentRepository {
    suspend fun getStudents(): Result<List<Student>>
}