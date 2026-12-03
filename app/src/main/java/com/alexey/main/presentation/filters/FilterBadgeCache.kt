package com.alexey.main.presentation.filters

import kotlinx.coroutines.flow.MutableStateFlow

class FilterBadgeCache {
    val showBadge = MutableStateFlow(false)
}
