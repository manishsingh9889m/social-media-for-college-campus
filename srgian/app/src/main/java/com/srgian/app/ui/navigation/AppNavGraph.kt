package com.srgian.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.srgian.app.ui.features.auth.LoginScreen
import com.srgian.app.ui.features.auth.RoleSelectionScreen
import com.srgian.app.ui.features.auth.SignupStudentScreen

@Composable
fun AppNavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onNavigateToSignup = { navController.navigate(Screen.RoleSelection.route) },
                onLoginSuccess = { 
                    navController.navigate(Screen.MainFeed.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.RoleSelection.route) {
            RoleSelectionScreen(
                onRoleSelected = { role ->
                    when (role) {
                        com.srgian.app.domain.model.UserRole.STUDENT -> navController.navigate(Screen.SignupStudent.route)
                        com.srgian.app.domain.model.UserRole.TEACHER -> navController.navigate(Screen.SignupTeacher.route)
                        com.srgian.app.domain.model.UserRole.AUTHORITY -> navController.navigate(Screen.SignupAuthority.route)
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.SignupStudent.route) {
            SignupStudentScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.MainFeed.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SignupTeacher.route) {
            com.srgian.app.ui.features.auth.SignupTeacherScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.MainFeed.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.SignupAuthority.route) {
            com.srgian.app.ui.features.auth.SignupAuthorityScreen(
                onSignupSuccess = {
                    navController.navigate(Screen.MainFeed.route) {
                        popUpTo(Screen.RoleSelection.route) { inclusive = true }
                    }
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.MainFeed.route) {
            com.srgian.app.ui.navigation.MainScreen(
                onNavigateToCreatePost = { navController.navigate(Screen.CreatePost.route) },
                onNavigateToEditProfile = { navController.navigate(Screen.EditProfile.route) },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }

        composable(Screen.CreatePost.route) {
            com.srgian.app.ui.features.feed.CreatePostScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.EditProfile.route) {
            com.srgian.app.ui.features.profile.EditProfileScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Settings.route) {
            com.srgian.app.ui.features.settings.SettingsScreen(
                onNavigateBack = { navController.popBackStack() },
                onLogout = {
                    // Navigate back to auth graph
                    navController.navigate("auth") {
                        popUpTo(Screen.MainFeed.route) { inclusive = true }
                    }
                }
            )
        }
    }
}
