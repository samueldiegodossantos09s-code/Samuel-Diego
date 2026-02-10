package com.lumi.microreader.ui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.lumi.microreader.data.local.ProgressStore
import com.lumi.microreader.data.repository.MockReadingRepository
import com.lumi.microreader.domain.usecase.GetReaderBlocksUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ReaderViewModel(
    private val progressStore: ProgressStore,
    getReaderBlocksUseCase: GetReaderBlocksUseCase
) : ViewModel() {

    private val blocks = getReaderBlocksUseCase()

    private val _uiState = MutableStateFlow(
        ReaderUiState(
            blocks = blocks,
            currentBlock = blocks.firstOrNull()
        )
    )
    val uiState: StateFlow<ReaderUiState> = _uiState.asStateFlow()

    init {
        loadProgress()
    }

    fun onContinue() {
        val state = _uiState.value
        val block = state.currentBlock ?: return

        val nextIndex = state.currentIndex + 1
        val isCompleted = nextIndex >= blocks.size

        _uiState.update {
            it.copy(
                currentIndex = nextIndex.coerceAtMost(blocks.lastIndex),
                currentBlock = if (isCompleted) null else blocks[nextIndex],
                reinforcementMessage = block.reinforcement,
                isCompleted = isCompleted
            )
        }

        viewModelScope.launch {
            progressStore.saveCurrentIndex(nextIndex)
        }
    }

    private fun loadProgress() {
        viewModelScope.launch {
            progressStore.currentIndexFlow.collect { savedIndex ->
                val normalizedIndex = savedIndex.coerceIn(0, blocks.size)
                val completed = normalizedIndex >= blocks.size

                _uiState.update {
                    it.copy(
                        currentIndex = normalizedIndex.coerceAtMost(blocks.lastIndex.coerceAtLeast(0)),
                        currentBlock = if (completed || blocks.isEmpty()) null else blocks[normalizedIndex],
                        reinforcementMessage = if (normalizedIndex > 0) {
                            blocks[(normalizedIndex - 1).coerceIn(blocks.indices)].reinforcement
                        } else {
                            ""
                        },
                        isCompleted = completed
                    )
                }
            }
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val repository = MockReadingRepository()
                    val useCase = GetReaderBlocksUseCase(repository)
                    val store = ProgressStore(context.applicationContext)
                    return ReaderViewModel(store, useCase) as T
                }
            }
    }
}
