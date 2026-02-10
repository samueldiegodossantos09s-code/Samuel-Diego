# MicroReader (inspirado no Lumi)

Aplicativo Android simples para iniciar o hábito de leitura com micro-blocos.

## O que já está implementado

- Leitura em blocos de 2 linhas (dados mockados).
- Exibição de apenas um bloco por vez.
- Botão **Continuar** para avançar.
- Mensagem curta de reforço positivo após cada avanço.
- Salvamento local do progresso com DataStore.
- Interface minimalista em Jetpack Compose.

## Estrutura

- `data/local`: persistência local do progresso.
- `data/repository`: dados mockados da leitura.
- `domain/model`: modelos.
- `domain/usecase`: caso de uso para buscar blocos.
- `ui/screens`: tela principal de leitura.
- `ui/viewmodel`: estado e regras de navegação dos blocos.
- `ui/theme`: tema visual.

## Próximos passos sugeridos

1. Suporte a múltiplos textos e capítulos.
2. Metas diárias e lembretes.
3. Sincronização de progresso em nuvem.
4. Testes unitários de `ReaderViewModel`.
