package com.swagatmali.cleanmvi.data.remote

import com.swagatmali.cleanmvi.data.model.StudentDto
import retrofit2.http.GET

interface StudentApiService {

    @GET("")
    suspend fun getStudents() : List<StudentDto>
}