package com.swagatmali.cleanmvi.data.repository

import com.swagatmali.cleanmvi.data.model.toDomain
import com.swagatmali.cleanmvi.data.remote.StudentApiService
import com.swagatmali.cleanmvi.domain.model.Student
import com.swagatmali.cleanmvi.domain.repository.StudentRepository
import javax.inject.Inject

class StudentRepositoryImpl @Inject constructor(
    private val studentApiService: StudentApiService
) : StudentRepository {
    override suspend fun getStudents(): Result<List<Student>> {
        return try {
            val student =  studentApiService.getStudents().map { it.toDomain() }
            Result.success(student)
        } catch (e : Exception){
            Result.failure(e)
        }
    }
}