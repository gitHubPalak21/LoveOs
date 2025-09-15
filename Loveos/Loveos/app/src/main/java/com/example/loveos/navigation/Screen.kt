package com.example.loveos.navigation

import androidx.annotation.DrawableRes
import com.example.loveos.R

sealed class Screen(val route: String, val title: String, @DrawableRes val iconRes: Int) {
    object Splash : Screen("splash", "Splash", R.drawable.ic_launcher_foreground)
    object Onboarding : Screen("onboarding", "Onboarding", R.drawable.ic_launcher_foreground)
    object Quizzes : Screen("quizzes", "Quizzes", R.drawable.ic_launcher_foreground)
    object Dashboard : Screen("dashboard", "Dashboard", R.drawable.ic_launcher_foreground)
    object Bonding : Screen("bonding", "Bonding", R.drawable.ic_launcher_foreground)
    object Assistant : Screen("assistant", "Assistant", R.drawable.ic_launcher_foreground)
}

val bottomNavItems = listOf(
    Screen.Onboarding,
    Screen.Quizzes,
    Screen.Dashboard,
    Screen.Bonding,
    Screen.Assistant
)
