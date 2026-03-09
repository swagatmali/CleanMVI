package com.swagatmali.cleanmvi.data.remote

import com.swagatmali.cleanmvi.data.model.StudentDto

interface StudentRemoteDataSource {

    suspend fun getStudents() : List<StudentDto>
}