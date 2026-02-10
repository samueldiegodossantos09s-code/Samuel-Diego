package com.lumi.microreader.domain.usecase

import com.lumi.microreader.data.repository.MockReadingRepository
import com.lumi.microreader.domain.model.ReadingBlock

class GetReaderBlocksUseCase(
    private val repository: MockReadingRepository
) {
    operator fun invoke(): List<ReadingBlock> = repository.getBlocks()
}
