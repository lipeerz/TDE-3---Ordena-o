# TDE 3 - Ordenação

## Objetivo do Trabalho

O objetivo deste trabalho é implementar e comparar o desempenho de três algoritmos de ordenação: **Bubble Sort com flag de parada**, **Selection Sort** e **Cocktail Sort**, além de mais três algoritmos opcionais (**Comb Sort**, **Gnome Sort** e **Bucket Sort**). A análise será realizada sobre três vetores distintos:

- **Vetor 1:** Aleatório → `{12, 18, 9, 25, 17, 31, 22, 27, 16, 13, 19, 23, 20, 30, 14, 11, 15, 24, 26, 28}`
- **Vetor 2:** Ordenado → `{5, 7, 9, 10, 12, 14, 15, 17, 19, 21, 22, 23, 24, 25, 27, 28, 29, 30, 31, 32}`
- **Vetor 3:** Inverso → `{99, 85, 73, 60, 50, 40, 35, 30, 25, 20, 15, 14, 13, 12, 11, 10, 9, 8, 7, 6}`

O objetivo é comparar **o número de trocas e o número de iterações** de cada algoritmo, e ranquear **quem foi mais eficiente em cada situação**.

---

- **Aluno:** Alan Filipe  
- **Instituição:** PUCPR

---

## Algoritmos Implementados

| Algoritmo       | Descrição breve |
|-----------------|----------------|
| Bubble Sort (com flag) | Ordenação básica com otimização de parada antecipada. |
| Selection Sort  | Seleciona o menor elemento e o coloca na posição correta. |
| Cocktail Sort   | Variação bidirecional do Bubble Sort. |
| Comb Sort       | Aperfeiçoamento do Bubble Sort com “saltos” (gaps). |
| Gnome Sort      | Ordena comparando pares adjacentes como um gnomo “andando”. |
| Bucket Sort     | Distribui os elementos em “baldes” e os ordena separadamente. |

---
### Vetor 1 (Aleatório)

| Algoritmo       | Trocas | Iterações |
|-----------------|--------|-----------|
| Bubble Sort     | 78     | 180       |
| Selection Sort  | 18     | 190       |
| Cocktail Sort   | 78     | 154       |
| Comb Sort       | 22     | 129       |
| Gnome Sort      | 78     | 176       |
| Bucket Sort     | 19     | 39        |

### Vetor 2 (Ordenado)

| Algoritmo       | Trocas | Iterações |
|-----------------|--------|-----------|
| Bubble Sort     | 0      | 19        |
| Selection Sort  | 0      | 190       |
| Cocktail Sort   | 0      | 19        |
| Comb Sort       | 0      | 110       |
| Gnome Sort      | 0      | 20        |
| Bucket Sort     | 0      | 20        |

### Vetor 3 (Inverso)

| Algoritmo       | Trocas | Iterações |
|-----------------|--------|-----------|
| Bubble Sort     | 190    | 190       |
| Selection Sort  | 10     | 190       |
| Cocktail Sort   | 190    | 190       |
| Comb Sort       | 18     | 129       |
| Gnome Sort      | 190    | 400       |
| Bucket Sort     | 74     | 94        |



## Ranking de Eficiência

### Menos Trocas
| Vetor          | Melhor Algoritmo | Trocas |
|----------------|-----------------|--------|
| Vetor 1        | Selection Sort  | 18     |
| Vetor 2        | Todos iguais    | 0      |
| Vetor 3        | Comb Sort       | 18     |

### Menos Iterações
| Vetor          | Melhor Algoritmo | Iterações |
|----------------|-----------------|-----------|
| Vetor 1        | Bucket Sort     | 39        |
| Vetor 2        | Bubble / Cocktail | 19      |
| Vetor 3        | Bucket Sort     | 94        |

