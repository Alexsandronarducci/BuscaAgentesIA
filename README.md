## Parte 1 — Jogo da Velha

## Resumo do código

O projeto implementa uma versão do **Jogo da Velha 4x4** em Java, com interface gráfica, permitindo que um jogador humano enfrente uma IA. O jogador humano utiliza o símbolo **X** e a IA utiliza **O**. A regra de vitória consiste em formar **4 símbolos em linha**, seja na horizontal, vertical ou diagonal.

A lógica do jogo foi organizada em classes separadas. A classe `Board` representa o tabuleiro e controla regras como jogadas válidas, verificação de vitória, empate e avaliação heurística. A classe `Move` representa uma jogada possível. A classe `MinimaxAI` implementa o algoritmo **Minimax com poda alfa-beta**, responsável por escolher a melhor jogada da IA. As classes `SearchResult` e `AIResult` armazenam informações sobre a busca, como pontuação, número de nós avaliados, tempo de execução e melhor jogada encontrada. Já a classe `GameScreen` é responsável pela interface visual, exibindo o tabuleiro, permitindo as jogadas do usuário e mostrando indicadores de desempenho da IA.

Durante a execução, a IA registra os seguintes indicadores:

- **Número de nós avaliados**
- **Tempo de execução**
- **Melhor jogada encontrada**

Esses dados ajudam a observar o custo computacional da busca competitiva no jogo.

## Sobre a poda alfa-beta

A poda alfa-beta não altera a decisão final do Minimax porque ela não muda o critério usado para escolher a melhor jogada. O algoritmo continua buscando a melhor decisão possível para a IA e a pior para o adversário, exatamente como no Minimax tradicional.

A diferença é que a poda alfa-beta elimina ramos da árvore de busca que já não podem influenciar o resultado final. Em outras palavras, quando o algoritmo percebe que determinado caminho será pior do que outro já analisado, ele interrompe a exploração desse ramo. Assim, evita cálculos desnecessários.

Por isso, a melhor jogada escolhida no final continua sendo a mesma que seria encontrada pelo Minimax tradicional. O ganho está no desempenho: a poda alfa-beta reduz a quantidade de nós avaliados e o tempo de execução, tornando a busca mais eficiente.

---

## Parte 2 — Busca Local com Simulated Annealing

## Resumo do código

O projeto implementa uma solução para o problema do **Caixeiro-Viajante** utilizando o algoritmo **Simulated Annealing** em Python. O objetivo é encontrar uma rota com menor distância possível, passando por todas as cidades exatamente uma vez e retornando ao ponto inicial. Cada cidade possui coordenadas em um plano cartesiano e a qualidade da solução é medida pela distância total percorrida.

A lógica do algoritmo foi organizada em funções separadas. A estrutura `cidades` representa o conjunto de cidades e suas coordenadas. A função `distancia` calcula a distância entre duas cidades utilizando a distância euclidiana. A função `calcular_custo` é responsável por calcular o custo total da rota, somando todas as distâncias percorridas e incluindo o retorno para a cidade inicial.

A função `gerar_vizinho` cria novas possibilidades de solução realizando trocas aleatórias entre posições da rota atual. Já a função `simulated_annealing` implementa o algoritmo principal, controlando temperatura, taxa de resfriamento, geração de vizinhos e decisão de aceitação de novas soluções.

Durante a execução, o algoritmo inicia com uma solução aleatória e tenta melhorar gradualmente a rota encontrada. Em alguns momentos, ele aceita soluções piores temporariamente para evitar ficar preso em ótimos locais e aumentar a exploração do espaço de busca.

Ao final da execução, o sistema retorna:

- **Melhor rota encontrada**
- **Custo da melhor rota**
- **Histórico da evolução do custo**
- **Representação gráfica da rota final**

Esses dados permitem observar como o algoritmo evolui ao longo das iterações e como a qualidade da solução melhora durante o processo.

## Sobre o Simulated Annealing

O Simulated Annealing é um algoritmo de busca local inspirado no processo físico de recozimento de metais. Durante o aquecimento e resfriamento controlado, o material reorganiza sua estrutura interna até atingir um estado mais estável e com menor energia.

Aplicando esse conceito em otimização, o algoritmo inicia com uma temperatura alta permitindo maior liberdade para explorar diferentes soluções. Conforme a temperatura diminui, a aceitação de soluções piores também reduz, fazendo com que a busca se torne mais seletiva.

A decisão de aceitar uma solução pior ocorre com base em uma probabilidade calculada utilizando a diferença de custo entre as soluções e a temperatura atual.

Esse comportamento diferencia o Simulated Annealing de algoritmos puramente gulosos como Hill Climbing, pois reduz significativamente a chance de ficar preso em ótimos locais.

O objetivo final não é garantir a solução perfeita, mas encontrar uma solução suficientemente boa com custo computacional reduzido, especialmente em problemas com muitas combinações possíveis como o problema do Caixeiro-Viajante.
