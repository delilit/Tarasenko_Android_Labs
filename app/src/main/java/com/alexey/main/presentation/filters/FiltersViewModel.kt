package com.alexey.main.presentation.filters

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.domain.repository.FiltersRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class FiltersViewModel(
    private val repository: FiltersRepository,
    private val badgeCache: FilterBadgeCache,
) : ViewModel() {

    val text = MutableStateFlow("")

    init {
        viewModelScope.launch {
            text.value = repository.text.first()
        }
    }

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.saveText(text.value)
            badgeCache.showBadge.value = text.value.isNotEmpty()
            onDone()
        }
    }
}
