package id.ac.unp.ft.informatika.oksabayu_uas.data.remote

import com.google.firebase.firestore.FirebaseFirestore
import id.ac.unp.ft.informatika.oksabayu_uas.data.model.Student

class FirestoreService {
    private val db = FirebaseFirestore.getInstance()
    private val col = db.collection("students")

    fun addStudent(student: Student, onDone: (() -> Unit)? = null, onError: ((Exception) -> Unit)? = null) {
        // pakai NIM sebagai document id supaya unik & gampang delete
        col.document(student.nim)
            .set(student)
            .addOnSuccessListener { onDone?.invoke() }
            .addOnFailureListener { e -> onError?.invoke(e) }
    }

    fun deleteStudent(student: Student, onDone: (() -> Unit)? = null, onError: ((Exception) -> Unit)? = null) {
        col.document(student.nim)
            .delete()
            .addOnSuccessListener { onDone?.invoke() }
            .addOnFailureListener { e -> onError?.invoke(e) }
    }
}
