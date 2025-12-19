package id.ac.unp.ft.informatika.oksabayu_uas.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import id.ac.unp.ft.informatika.oksabayu_uas.data.model.Student
import id.ac.unp.ft.informatika.oksabayu_uas.data.repository.StudentRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class StudentViewModel(private val repo: StudentRepository) : ViewModel() {

    val students: StateFlow<List<Student>> = repo.getAllStudents()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addStudent(name: String, nim: String, major: String) {
        viewModelScope.launch {
            repo.insert(Student(name = name, nim = nim, major = major))
        }
    }

    fun deleteStudent(student: Student) {
        viewModelScope.launch {
            repo.delete(student)
        }
    }
}
