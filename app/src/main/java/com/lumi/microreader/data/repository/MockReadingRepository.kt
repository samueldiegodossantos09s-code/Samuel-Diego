package com.lumi.microreader.data.repository

import com.lumi.microreader.domain.model.ReadingBlock

class MockReadingRepository {
    fun getBlocks(): List<ReadingBlock> = listOf(
        ReadingBlock(
            id = 0,
            content = "Comece pequeno.\nDuas linhas por vez já contam.",
            reinforcement = "Excelente início. Você já está em movimento."
        ),
        ReadingBlock(
            id = 1,
            content = "A leitura não é corrida.\nÉ presença no agora.",
            reinforcement = "Muito bem. Constância vale mais que velocidade."
        ),
        ReadingBlock(
            id = 2,
            content = "Cada bloco lido\né um passo no seu ritmo.",
            reinforcement = "Você está construindo um novo hábito."
        ),
        ReadingBlock(
            id = 3,
            content = "Quando terminar este trecho,\nrespire e siga com calma.",
            reinforcement = "Perfeito. Você concluiu mais um micro-bloco."
        )
    )
}
