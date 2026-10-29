# Jogo de Adivinhação

Um aplicativo Android divertido e interativo de adivinhação de números, desenvolvido em **Kotlin** utilizando as mais recentes tecnologias do ecossistema Android, como **Jetpack Compose**, **Material 3** e **Compose Navigation**.

## Características

- **Tela Inicial Interativa**: Interface acolhedora com elementos visuais animados e botão para iniciar a partida.
- **Lógica de Jogo Dinâmica**: O aplicativo gera um número secreto aleatório entre 1 e 100 a cada nova rodada.
- **Feedback em Tempo Real**: Fornece dicas instantâneas se o número secreto é maior ou menor do que o palpite inserido.
- **Tela de Vitória**: Celebra a conquista do jogador com um troféu animado e opção para reiniciar a partida.
- **Interface Reativa e Moderna**: Construída inteiramente com Jetpack Compose com suporte ao modo Edge-to-Edge.
- **Design e Tema Material 3**: Visual limpo e intuitivo baseado nas diretrizes do Material Design 3.

## Tecnologias Utilizadas

- **Kotlin**: Linguagem principal do projeto, focada em código limpo, conciso e seguro.
- **Jetpack Compose**: Toolkit declarativo para a construção rápida e reativa da UI.
- **Compose Navigation**: Para gerenciar a navegação fluida entre as telas do app (`InitialPage`, `GamePage` e `ResultPage`).
- **Compose Animation**: Animações contínuas de pulsação (`rememberInfiniteTransition`) para enriquecer a experiência visual.
- **Material 3 & Extended Icons**: Componentes visuais modernos e ampla biblioteca de ícones do Material Design.
- **Android Architecture Components**: Boas práticas de desenvolvimento e organização de telas.

## Arquitetura e Estrutura

O projeto adota uma estrutura limpa e bem organizada, dividida em módulos funcionais de UI e navegação:

- **UI (View / Pages)**:
  - `InitialPage`: Tela inicial com animação no ícone de interrogação e chamada para ação.
  - `GamePage`: Tela central do jogo com entrada de números, validação e exibição das dicas.
  - `ResultPage`: Tela de celebração com animação de troféu e opção de reiniciar o jogo.
- **Navigation**:
  - `AppNavigation`: Gerenciador centralizado de rotas (`AppRoutes.INITIAL`, `AppRoutes.GAME`, `AppRoutes.RESULT`).
- **Theme**:
  - `JogoAdvinhacaoTheme`: Definição da paleta de cores, tipografia e estilo visual do app.

## Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/jogo-advinhacao.git
   ```
2. Abra o projeto no **Android Studio** (versão recomendada: Ladybug ou superior).
3. Aguarde a sincronização das dependências do Gradle.
4. Conecte um dispositivo físico (com Depuração USB ativa) ou inicie um emulador Android (API 24 ou superior).
5. Execute o aplicativo clicando no botão **Run** (ou `Shift + F10`).

## Próximos Passos para o Projeto

- [ ] Adicionar um limite de tentativas para aumentar o nível de desafio.
- [ ] Implementar seletor de níveis de dificuldade (Fácil: 1-50, Médio: 1-100, Difícil: 1-500).
- [ ] Migrar o gerenciamento de estado da UI para um `ViewModel` utilizando `StateFlow`.
- [ ] Adicionar histórico de melhores pontuações com persistência local (usando DataStore ou Room).
- [ ] Adicionar efeitos sonoros e haptics (vibração) para palpites e vitória.
- [ ] Criar testes unitários para a lógica do jogo e testes de UI no Compose.

## Contribuição

Contribuições são muito bem-vindas! Sinta-se à vontade para abrir *issues*, sugerir melhorias ou enviar *pull requests*.
