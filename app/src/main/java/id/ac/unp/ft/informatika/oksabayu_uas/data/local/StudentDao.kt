package id.ac.unp.ft.informatika.oksabayu_uas.data.local

import androidx.room.*
import id.ac.unp.ft.informatika.oksabayu_uas.data.model.Student
import kotlinx.coroutines.flow.Flow

@Dao
interface StudentDao {

    @Query("SELECT * FROM students ORDER BY id DESC")
    fun getAllStudents(): Flow<List<Student>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(student: Student)

    @Update
    suspend fun update(student: Student)

    @Delete
    suspend fun delete(student: Student)

    @Query("SELECT * FROM students WHERE id = :id LIMIT 1")
    suspend fun getById(id: Int): Student?
}
