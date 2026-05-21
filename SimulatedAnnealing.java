import random
import math
import matplotlib.pyplot as plt

# Para reproduzir sempre o mesmo resultado
random.seed(42)

# ============================================================
# SIMULATED ANNEALING - CAIXEIRO-VIAJANTE
# ============================================================
# Objetivo:
# Encontrar uma rota curta passando por todas as cidades uma vez
# e retornando para a cidade inicial.
#
# A solução é representada por uma lista com a ordem das cidades.
# Exemplo: [0, 2, 1, 4, 3]
#
# A função de custo é a distância total da rota.
# Quanto menor a distância, melhor a solução.
# ============================================================


# -----------------------------
# 1. Definição das cidades
# -----------------------------
cidades = {
    0: (10, 20),
    1: (20, 40),
    2: (30, 10),
    3: (40, 30),
    4: (50, 50),
    5: (60, 20),
    6: (70, 40),
    7: (80, 10),
    8: (90, 30),
    9: (100, 50)
}


# -----------------------------
# 2. Função de distância
# -----------------------------
def distancia(cidade_a, cidade_b):
    x1, y1 = cidades[cidade_a]
    x2, y2 = cidades[cidade_b]

    # Correção aplicada aqui
    return math.sqrt((x2 - x1) ** 2 + (y2 - y1) ** 2)


# -----------------------------
# 3. Função de custo da rota
# -----------------------------
def calcular_custo(rota):
    custo = 0

    for i in range(len(rota) - 1):
        custo += distancia(rota[i], rota[i + 1])

    # Retorna para a cidade inicial
    custo += distancia(rota[-1], rota[0])

    return custo


# -----------------------------
# 4. Geração de vizinho
# -----------------------------
def gerar_vizinho(rota):
    nova_rota = rota.copy()

    i, j = random.sample(range(len(nova_rota)), 2)
    nova_rota[i], nova_rota[j] = nova_rota[j], nova_rota[i]

    return nova_rota


# -----------------------------
# 5. Simulated Annealing
# -----------------------------
def simulated_annealing(
    temperatura_inicial=1000,
    temperatura_minima=0.01,
    taxa_resfriamento=0.95,
    iteracoes_por_temperatura=100
):

    rota_atual = list(cidades.keys())
    random.shuffle(rota_atual)

    custo_atual = calcular_custo(rota_atual)

    melhor_rota = rota_atual.copy()
    melhor_custo = custo_atual

    temperatura = temperatura_inicial

    historico_custos = []

    while temperatura > temperatura_minima:

        for _ in range(iteracoes_por_temperatura):

            vizinho = gerar_vizinho(rota_atual)
            custo_vizinho = calcular_custo(vizinho)

            diferenca = custo_vizinho - custo_atual

            if diferenca < 0:
                rota_atual = vizinho
                custo_atual = custo_vizinho

            else:
                probabilidade = math.exp(-diferenca / temperatura)

                if random.random() < probabilidade:
                    rota_atual = vizinho
                    custo_atual = custo_vizinho

            if custo_atual < melhor_custo:
                melhor_rota = rota_atual.copy()
                melhor_custo = custo_atual

        historico_custos.append(melhor_custo)

        temperatura *= taxa_resfriamento

    return melhor_rota, melhor_custo, historico_custos


# -----------------------------
# 6. Execução
# -----------------------------
melhor_rota, melhor_custo, historico = simulated_annealing()

print("Melhor rota encontrada:")
print(melhor_rota)

print("\nCusto da melhor rota:")
print(round(melhor_custo, 2))


# -----------------------------
# 7. Gráfico da evolução do custo
# -----------------------------
plt.plot(historico)
plt.title("Evolução do custo - Simulated Annealing")
plt.xlabel("Etapas de resfriamento")
plt.ylabel("Melhor custo encontrado")
plt.show()


# -----------------------------
# 8. Gráfico da melhor rota
# -----------------------------
def plotar_rota(rota):

    x = [cidades[cidade][0] for cidade in rota]
    y = [cidades[cidade][1] for cidade in rota]

    x.append(cidades[rota[0]][0])
    y.append(cidades[rota[0]][1])

    plt.plot(x, y, marker="o")

    for cidade in cidades:
        plt.text(
            cidades[cidade][0],
            cidades[cidade][1],
            str(cidade)
        )

    plt.title("Melhor rota encontrada")
    plt.xlabel("Coordenada X")
    plt.ylabel("Coordenada Y")

    plt.show()


plotar_rota(melhor_rota)
