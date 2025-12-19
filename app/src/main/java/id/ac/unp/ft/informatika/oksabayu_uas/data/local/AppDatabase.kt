package id.ac.unp.ft.informatika.oksabayu_uas.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import id.ac.unp.ft.informatika.oksabayu_uas.data.model.Student

@Database(entities = [Student::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun studentDao(): StudentDao
}
