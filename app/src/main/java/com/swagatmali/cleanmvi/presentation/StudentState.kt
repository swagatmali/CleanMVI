package com.swagatmali.cleanmvi.presentation

import com.swagatmali.cleanmvi.domain.model.Student

data class StudentState(
    val isLoading: Boolean = false,
    val students: List<Student> = emptyList(),
    val error: String? = null
)
