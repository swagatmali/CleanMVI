package com.swagatmali.cleanmvi.data.remote

import com.swagatmali.cleanmvi.data.model.StudentDto
import javax.inject.Inject

class StudentRemoteDataSourceImpl @Inject constructor(
    private val apiService: StudentApiService
) : StudentRemoteDataSource {
    override suspend fun getStudents(): List<StudentDto> {
        return apiService.getStudents()
    }
}