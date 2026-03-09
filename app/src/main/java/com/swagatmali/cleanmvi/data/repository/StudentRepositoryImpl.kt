package com.swagatmali.cleanmvi.data.repository

import com.swagatmali.cleanmvi.data.model.toDomain
import com.swagatmali.cleanmvi.data.remote.StudentRemoteDataSource
import com.swagatmali.cleanmvi.domain.model.Student
import com.swagatmali.cleanmvi.domain.repository.StudentRepository
import com.swagatmali.cleanmvi.util.NetworkConnectivityObserver
import javax.inject.Inject

class StudentRepositoryImpl @Inject constructor(
    private val studentRemoteDataSource: StudentRemoteDataSource,
    private val connectivityObserver: NetworkConnectivityObserver
) : StudentRepository {
    override suspend fun getStudents(): Result<List<Student>> {
        return try {
            if (connectivityObserver.isConnected()) {
                val student = studentRemoteDataSource.getStudents().map { it.toDomain() }
                Result.success(student)
            } else
                Result.failure(Exception("No Internet"))
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}