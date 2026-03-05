package com.swagatmali.cleanmvi.presentation

sealed class StudentIntent() {
    object LoadingStudents : StudentIntent()
    object RefreshStudents : StudentIntent()
}
