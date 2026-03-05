package com.swagatmali.cleanmvi.data.model

import com.google.gson.annotations.SerializedName
import com.swagatmali.cleanmvi.domain.model.Student

data class StudentDto(
    @SerializedName("rollNumber")
    val rollNumber: Int,
    @SerializedName("firstName")
    val firstName: String,
    @SerializedName("lastName")
    val lastName: String,
    @SerializedName("mobileNumber")
    val mobileNumber: Long,
)

fun StudentDto.toDomain(): Student {
    return Student(
        rollNumber = rollNumber,
        firstName = firstName,
        lastName = lastName,
        mobileNumber = mobileNumber
    )
}
