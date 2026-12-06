package com.millentec.compose.uikit.viewmodels

import com.millentec.compose.uikit.foundation.Pages
import com.millentec.compose.uikit.navigation.UIKitNavigationState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

object MainViewModel {
    val navigation = UIKitNavigationState(
        initialPage = Pages.Home,
        homePage = Pages.Home,
    )

    private val _navigationDockVisible = MutableStateFlow(true)
    val navigationDockVisible = _navigationDockVisible.asStateFlow()

    fun navigationDockVisible(
        visible: Boolean,
    ) {
        _navigationDockVisible.value = visible
    }
}