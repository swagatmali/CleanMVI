package com.swagatmali.cleanmvi.data.remote

import com.swagatmali.cleanmvi.data.model.StudentDto
import retrofit2.http.GET
import retrofit2.http.Query

interface StudentApiService {

    @GET("exec")
    suspend fun getStudents(
        @Query("action") action: String = "getAll"
    ): List<StudentDto>
}