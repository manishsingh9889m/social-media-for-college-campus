package com.srgian.app.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object RoleSelection : Screen("role_selection")
    object Login : Screen("login")
    object SignupStudent : Screen("signup_student")
    object SignupTeacher : Screen("signup_teacher")
    object SignupAuthority : Screen("signup_authority")
    object MainFeed : Screen("main_feed")
    object CreatePost : Screen("create_post")
    object EditProfile : Screen("edit_profile")
    object Settings : Screen("settings")
}
