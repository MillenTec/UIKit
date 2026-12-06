package com.millentec.compose.uikit.navigation

import com.millentec.compose.uikit.foundation.UIKitNavigationType
import com.millentec.compose.uikit.foundation.UIKitNavigationType.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

internal sealed class PageSwitchAnimateType {
    object Jump : PageSwitchAnimateType()
    object Forward : PageSwitchAnimateType()
    data class Backward(val depth: Int) : PageSwitchAnimateType()
}

class UIKitNavigationState<S>(
    val initialPage: S,
    val homePage: S
) {
    private val _historyPages: MutableList<S> = if (initialPage == homePage)
        mutableListOf(initialPage)
    else mutableListOf(homePage, initialPage)
    private var _pageDepth: Int = 0

    private val _page = MutableStateFlow(initialPage)
    val page: StateFlow<S> = _page.asStateFlow()

    private val _hasHistoryPages = MutableStateFlow(initialPage != homePage)
    val hasHistoryPages: StateFlow<Boolean> = _hasHistoryPages.asStateFlow()

    private val _pageSwitchType = MutableStateFlow<PageSwitchAnimateType>(PageSwitchAnimateType.Jump)
    internal val pageSwitchType = _pageSwitchType.asStateFlow()

    fun navTo(page: S, isAddInHistory: Boolean = true, type: UIKitNavigationType = UIKitNavigationType.Jump){
        // 若仅是设置下面的 targetContentZIndex 为负数的话, 其深度会一直保留, 导致下一次切换是的目标页面于原页面在同一深度(-1)
        // 故使深度递增, 保证每一次切换时目标页面的深度都低于任何一个页面
        if (type == UIKitNavigationType.Backward){
            if (_pageDepth == Int.MAX_VALUE) _pageDepth = 0
            _pageDepth++
        } else{
            _pageDepth = 0
        }

        _pageSwitchType.value = when(type){
            Forward -> PageSwitchAnimateType.Forward
            Backward -> PageSwitchAnimateType.Backward(depth = _pageDepth)
            Jump -> PageSwitchAnimateType.Jump
        }

        _page.value = page
        if (isAddInHistory) {
            _historyPages.add(page)
            _hasHistoryPages.value = page != homePage
        }
    }

    fun goBack(){
        fun reset(){
            // 重设历史记录
            _historyPages.clear()
            _historyPages.add(homePage)
            _hasHistoryPages.value = false
        }

        if (_historyPages.isEmpty()) {
            reset()
            return
        }
        if (_historyPages.last() == homePage) {
            _hasHistoryPages.value = false
            return
        }
        _historyPages.removeAt(_historyPages.size-1)
        if (_historyPages.isEmpty()) {
            reset()
            return
        }
        val last = _historyPages.last()
        if (last == homePage) {
            reset()
        }
        navTo(last, false, Backward)
    }
}