package com.lumi.microreader.ui.viewmodel

import com.lumi.microreader.domain.model.ReadingBlock

data class ReaderUiState(
    val blocks: List<ReadingBlock> = emptyList(),
    val currentIndex: Int = 0,
    val currentBlock: ReadingBlock? = null,
    val reinforcementMessage: String = "",
    val isCompleted: Boolean = false
)
