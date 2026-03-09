package com.swagatmali.cleanmvi.data.repository

import com.swagatmali.cleanmvi.data.model.toDomain
import com.swagatmali.cleanmvi.data.remote.StudentRemoteDataSource
import com.swagatmali.cleanmvi.domain.model.Student
import com.swagatmali.cleanmvi.domain.repository.StudentRepository
import javax.inject.Inject

class StudentRepositoryImpl @Inject constructor(
    private val studentRemoteDataSource: StudentRemoteDataSource
) : StudentRepository {
    override suspend fun getStudents(): Result<List<Student>> {
        return try {
            val student = studentRemoteDataSource.getStudents().map { it.toDomain() }
            Result.success(student)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}