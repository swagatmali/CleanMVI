package com.swagatmali.cleanmvi.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swagatmali.cleanmvi.domain.usecase.GetStudentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class StudentViewModel @Inject constructor(
    private val getStudentUseCase: GetStudentUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(StudentState())
    val state: StateFlow<StudentState> = _state.asStateFlow()

    init {
        processIntent(StudentIntent.LoadingStudents)
    }

    private fun processIntent(intent: StudentIntent) {
        when (intent) {
            StudentIntent.LoadingStudents -> fetchStudents()
            StudentIntent.RefreshStudents -> fetchStudents()
        }

    }

    private fun fetchStudents() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }

            getStudentUseCase()
                .onSuccess { students ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            students = students
                        )
                    }
                }
                .onFailure { exception ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = exception.message ?: "An unexpected error"
                        )
                    }
                }
        }
    }
}