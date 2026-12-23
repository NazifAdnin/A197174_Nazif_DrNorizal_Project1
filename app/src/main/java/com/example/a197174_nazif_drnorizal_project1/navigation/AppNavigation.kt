
package com.example.a197174_nazif_drnorizal_project1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a197174_nazif_drnorizal_project1.viewmodel.EduSparkViewModel
import com.example.a197174_nazif_drnorizal_project1.screens.HomeScreen
import com.example.a197174_nazif_drnorizal_project1.screens.ClassDetailsScreen
import com.example.a197174_nazif_drnorizal_project1.screens.EnrollmentScreen
import com.example.a197174_nazif_drnorizal_project1.screens.ProfileScreen
import com.example.a197174_nazif_drnorizal_project1.screens.MyEnrollmentsScreen

object AppRoutes {
    const val HOME = "home"
    const val CLASS_DETAILS = "class_details"
    const val ENROLLMENT = "enrollment"
    const val PROFILE = "profile"
    const val MY_ENROLLMENTS = "my_enrollments"
}

@Composable
fun AppNavigation(
    viewModel: EduSparkViewModel,
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = AppRoutes.HOME
    ) {

        composable(AppRoutes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onClassClick = { classData ->
                    viewModel.selectClass(classData)
                    navController.navigate(AppRoutes.CLASS_DETAILS)
                },
                onProfileClick = {
                    navController.navigate(AppRoutes.PROFILE)
                },
                onEnrollmentsClick = {
                    navController.navigate(AppRoutes.MY_ENROLLMENTS)
                }
            )
        }

        composable(AppRoutes.CLASS_DETAILS) {
            ClassDetailsScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onEnrollClick = {
                    navController.navigate(AppRoutes.ENROLLMENT)
                }
            )
        }

        composable(AppRoutes.ENROLLMENT) {
            EnrollmentScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                },
                onComplete = {
                    navController.navigate(AppRoutes.MY_ENROLLMENTS) {
                        popUpTo(AppRoutes.HOME)
                    }
                }
            )
        }

        composable(AppRoutes.PROFILE) {
            ProfileScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }

        composable(AppRoutes.MY_ENROLLMENTS) {
            MyEnrollmentsScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
