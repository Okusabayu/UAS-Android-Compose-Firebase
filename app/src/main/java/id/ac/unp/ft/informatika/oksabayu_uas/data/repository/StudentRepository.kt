package id.ac.unp.ft.informatika.oksabayu_uas.data.repository

import id.ac.unp.ft.informatika.oksabayu_uas.data.local.StudentDao
import id.ac.unp.ft.informatika.oksabayu_uas.data.model.Student
import id.ac.unp.ft.informatika.oksabayu_uas.data.remote.FirestoreService
import kotlinx.coroutines.flow.Flow

class StudentRepository(
    private val dao: StudentDao,
    private val firestore: FirestoreService
) {

    fun getAllStudents(): Flow<List<Student>> = dao.getAllStudents()

    suspend fun insert(student: Student) {
        // Simpan lokal (offline)
        dao.insert(student)

        // Simpan cloud (online)
        firestore.addStudent(student)
    }

    suspend fun delete(student: Student) {
        // Hapus lokal
        dao.delete(student)

        // Hapus cloud
        firestore.deleteStudent(student)
    }

    suspend fun update(student: Student) {
        dao.update(student)
        firestore.addStudent(student) // update di Firestore cukup set() lagi
    }

    suspend fun getById(id: Int): Student? = dao.getById(id)
}
