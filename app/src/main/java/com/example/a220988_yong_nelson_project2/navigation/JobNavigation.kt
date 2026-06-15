package com.example.a220988_yong_nelson_project2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a220988_yong_nelson_project2.screen.*
import com.example.a220988_yong_nelson_project2.viewmodel.JobViewModel

enum class JobScreens { Login, Dashboard, Details, Profile, Success, Scanner, ApiJobs }

@Composable
fun JobBridgeApp() {
    val navController = rememberNavController()
    val viewModel: JobViewModel = viewModel()
    val uiState by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = JobScreens.Login.name) {
        composable(JobScreens.Login.name) {
            SignInPage { name -> viewModel.login(name); navController.navigate(JobScreens.Dashboard.name) }
        }
        composable(JobScreens.Dashboard.name) {
            JobBridgeMainPage(
                uiState = uiState,
                jobs = viewModel.jobs,
                onJobClick = { id -> navController.navigate("${JobScreens.Details.name}/$id") },
                onProfileClick = { navController.navigate(JobScreens.Profile.name) },
                onScannerClick = { navController.navigate(JobScreens.Scanner.name) },
                onApiJobsClick = { navController.navigate(JobScreens.ApiJobs.name) }
            )
        }
        composable("${JobScreens.Details.name}/{jobId}", arguments = listOf(navArgument("jobId") { type = NavType.IntType })) { entry ->
            val jobId = entry.arguments?.getInt("jobId") ?: 0
            val job = viewModel.jobs.find { it.id == jobId }
            JobDetailsScreen(
                job = job,
                onBack = { navController.popBackStack() },
                onApply = { viewModel.applyForJob(jobId); navController.navigate(JobScreens.Success.name) }
            )
        }
        composable(JobScreens.Profile.name) {
            ProfileScreen(
                uiState = uiState,
                allJobs = viewModel.jobs,
                onBack = { navController.popBackStack() },
                onLogout = { viewModel.logout(); navController.navigate(JobScreens.Login.name) { popUpTo(0) } }
            )
        }
        composable(JobScreens.Success.name) {
            SuccessScreen { navController.popBackStack(JobScreens.Dashboard.name, false) }
        }
        composable(JobScreens.Scanner.name) {
            ScannerScreen(
                onBack = { navController.popBackStack() },
                onBarcodeScanned = { barcode ->
                    viewModel.setScannedBarcode(barcode)
                    navController.popBackStack()
                }
            )
        }
        composable(JobScreens.ApiJobs.name) {
            ApiJobsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}