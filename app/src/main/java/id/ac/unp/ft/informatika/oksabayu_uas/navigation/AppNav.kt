package id.ac.unp.ft.informatika.oksabayu_uas.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import id.ac.unp.ft.informatika.oksabayu_uas.ui.screen.StudentAddScreen
import id.ac.unp.ft.informatika.oksabayu_uas.ui.screen.StudentListScreen
import id.ac.unp.ft.informatika.oksabayu_uas.ui.viewmodel.StudentViewModel

@Composable
fun AppNav(vm: StudentViewModel) {
    val navController = rememberNavController()
    val students by vm.students.collectAsState()

    NavHost(
        navController = navController,
        startDestination = Routes.LIST
    ) {
        composable(Routes.LIST) {
            StudentListScreen(
                students = students,
                vm = vm,
                onAddClick = { navController.navigate(Routes.ADD) }
            )
        }
        composable(Routes.ADD) {
            StudentAddScreen(
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
