package com.swagatmali.cleanmvi.domain.usecase

import com.swagatmali.cleanmvi.domain.model.Student
import com.swagatmali.cleanmvi.domain.repository.StudentRepository
import javax.inject.Inject

class GetStudentUseCase @Inject constructor(
    private val studentRepository: StudentRepository
) {

    suspend operator fun invoke(): Result<List<Student>> {
        return studentRepository.getStudents()
    }
}