package com.swagatmali.cleanmvi.domain.model

import com.google.gson.annotations.SerializedName

data class Student(
    val rollNumber: Int,
    val firstName: String,
    val lastName: String,
    val mobileNumber: Long,
)
