package id.ac.unp.ft.informatika.oksabayu_uas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.room.Room
import id.ac.unp.ft.informatika.oksabayu_uas.data.local.AppDatabase
import id.ac.unp.ft.informatika.oksabayu_uas.data.remote.FirestoreService
import id.ac.unp.ft.informatika.oksabayu_uas.data.repository.StudentRepository
import id.ac.unp.ft.informatika.oksabayu_uas.navigation.AppNav
import id.ac.unp.ft.informatika.oksabayu_uas.ui.theme.OksaBayu_UASTheme
import id.ac.unp.ft.informatika.oksabayu_uas.ui.viewmodel.StudentViewModel
import id.ac.unp.ft.informatika.oksabayu_uas.ui.viewmodel.StudentViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "student_db"
        ).build()

        val repo = StudentRepository(
            db.studentDao(),
            FirestoreService()
        )

        val factory = StudentViewModelFactory(repo)

        setContent {
            OksaBayu_UASTheme {
                val vm: StudentViewModel = viewModel(factory = factory)
                AppNav(vm)
            }
        }
    }
}
