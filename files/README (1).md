# Trabalho 2 — Análise Comparativa dos Métodos de Ordenação

**Disciplina:** Algoritmos e Programação: Estruturas de Dados  
**Modalidade:** Individual / Grupo (1–3 participantes)

---

## Objetivo

Análise comparativa de tempo de execução dos sete principais algoritmos de ordenação:  
**Bubble Sort · Insertion Sort · Selection Sort · Heap Sort · Shell Sort · Merge Sort · Quick Sort**

---

## Estrutura do Projeto

```
SortingAnalysis.java   — código principal (todos os algoritmos + benchmark + estatísticas)
README.md              — este arquivo (resultados e análise)
```

---

## Como Executar

```bash
javac SortingAnalysis.java
java SortingAnalysis
```

> Requer Java 17+ (usa `switch` com expressões e lambdas).

---

## Metodologia Estatística

Para cada combinação de **(cenário × algoritmo × tamanho n)**:

1. **10 execuções** medindo o tempo em nanossegundos (`System.nanoTime()`).
2. **Média aritmética** das 10 medições:  
   `x̄ = (Σ xᵢ) / n`
3. **Variância amostral**:  
   `s² = Σ(xᵢ − x̄)² / (n − 1)`
4. **Desvio padrão**:  
   `s = √s²`
5. **Filtro:** descartam-se execuções fora de `[x̄ − s, x̄ + s]`
6. **Média final** = média somente dos valores dentro do intervalo.

### Exemplo (enunciado)

Tempos: `27633, 16974, 30396, 24081, 23686, 13816, 23291, 21317, 39081, 25264`

| Passo | Resultado |
|-------|-----------|
| Média `x̄` | 24.553,9 ns |
| Variância `s²` | 48.995.396,54 |
| Desvio padrão `s` | 6.999,67 ns |
| Intervalo | [17.554,23 ; 31.553,57] |
| Valores dentro | 27633, 30396, 24081, 23686, 23291, 21317, 25264 (7 valores) |
| **Média final** | **25.095 ns** |

---

## Cenários de Teste

| # | Cenário | Descrição |
|---|---------|-----------|
| 1 | **Crescente (sem rep.)** | `[1, 2, 3, ..., n]` |
| 2 | **Decrescente (sem rep.)** | `[n, n−1, ..., 1]` |
| 3 | **Aleatório (sem rep.)** | Fisher-Yates shuffle de `[1..n]` |
| 4 | **Aleatório (com rep.)** | valores em `[1, n/2]` com repetições |

---

## Resultados (tempo médio filtrado em nanossegundos)

> Algoritmos O(n²) não foram executados para n > 4096 (N/A).  
> Ambiente: Java 21 / `System.nanoTime()` / 10 execuções com filtro estatístico.

### Tabela 1 — Cenário 1: Crescente (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 3.744 | 6529 | 47957 | 17367 | 13800 | 18822 | **28143** |
| 256 | 4.625 | **7733** | 69900 | 17900 | 24444 | 14033 | 7667 |
| 512 | **9.556** | 13343 | 53300 | 36943 | 66757 | 51783 | 16367 |
| 1024 | **21.111** | 28033 | 130711 | 76625 | 27933 | 61867 | 33213 |
| 2048 | **35.800** | 57071 | 399500 | 130929 | 44550 | 106625 | 9750 |
| 4096 | **22.614** | 41657 | 1274643 | 207686 | 59833 | 166200 | 20056 |
| 8192 | N/A | N/A | N/A | 375529 | **17450** | 189700 | 40450 |
| 16384 | N/A | N/A | N/A | 740075 | **34713** | 542014 | 85420 |
| 32768 | N/A | N/A | N/A | 1552267 | **83457** | 962411 | 210067 |
| 65536 | N/A | N/A | N/A | 3363386 | **149386** | 2991863 | 377338 |

### Tabela 2 — Cenário 2: Decrescente (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 46186 | 26214 | 13422 | 1300 | 14700 | 31543 | 18167 |
| 256 | 79411 | 52067 | 45413 | 2778 | 4786 | 9438 | 7100 |
| 512 | 146900 | 98500 | 94763 | 6367 | 11867 | 19663 | 15680 |
| 1024 | 600550 | 501688 | 223033 | 35025 | 78450 | 44286 | 7200 |
| 2048 | 2460650 | 465420 | 703367 | 71500 | 29371 | 107843 | 22233 |
| 4096 | 9777871 | 2254217 | 2916400 | 243850 | 27929 | 191467 | 31567 |
| 8192 | N/A | N/A | N/A | 479514 | 60171 | 478471 | 69900 |
| 16384 | N/A | N/A | N/A | 781644 | 160033 | 928113 | 205986 |
| 32768 | N/A | N/A | N/A | 1760663 | 318414 | 978611 | 302686 |
| 65536 | N/A | N/A | N/A | 3109317 | 625771 | 1708511 | 652080 |

### Tabela 3 — Cenário 3: Aleatório (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 4000 | 933 | 2800 | 1400 | **800** | 5200 | 900 |
| 256 | 16429 | 3957 | 11211 | 3233 | 2733 | 5550 | **1967** |
| 512 | 157083 | 13350 | 46413 | 6688 | **5550** | 7789 | 4450 |
| 1024 | 559686 | 45488 | 177671 | 23914 | 34056 | 31917 | **9614** |
| 2048 | 1624756 | 160914 | 647200 | 87767 | 84100 | 88744 | **53863** |
| 4096 | 5957156 | 585925 | 2293044 | 222400 | 216700 | 241429 | **165257** |
| 8192 | N/A | N/A | N/A | 498917 | 436333 | 494650 | **371043** |
| 16384 | N/A | N/A | N/A | 1050975 | 1108738 | 1169938 | **921960** |
| 32768 | N/A | N/A | N/A | 2355578 | 2223713 | 2489644 | **1981044** |
| 65536 | N/A | N/A | N/A | 4976267 | 5140617 | 5119600 | **3869875** |

### Tabela 4 — Cenário 4: Aleatório (com repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 3822 | **933** | 2600 | 1300 | **700** | 2244 | 700 |
| 256 | 15200 | 4233 | 10429 | 3138 | 1729 | 5100 | **1938** |
| 512 | 158367 | 13122 | 44086 | 7250 | **4575** | 9850 | 4467 |
| 1024 | 583189 | 47650 | 178875 | 29675 | 29283 | 48400 | **9138** |
| 2048 | 1724414 | 175189 | 685775 | 82588 | 99086 | 105278 | **50913** |
| 4096 | 6921033 | 601133 | 2423514 | 222025 | 194375 | 231443 | **154700** |
| 8192 | N/A | N/A | N/A | 464333 | 440925 | 495122 | **399822** |
| 16384 | N/A | N/A | N/A | 1094133 | 1046929 | 1123057 | **822133** |
| 32768 | N/A | N/A | N/A | 2368833 | 2488150 | 2478417 | **1867989** |
| 65536 | N/A | N/A | N/A | 5627967 | 5593583 | 7098567 | **3786788** |

---

## Complexidade Assintótica

| Algoritmo | Melhor | Médio | Pior | Espaço |
|-----------|--------|-------|------|--------|
| Bubble Sort | O(n) | O(n²) | O(n²) | O(1) |
| Insertion Sort | O(n) | O(n²) | O(n²) | O(1) |
| Selection Sort | O(n²) | O(n²) | O(n²) | O(1) |
| Heap Sort | O(n log n) | O(n log n) | O(n log n) | O(1) |
| Shell Sort | O(n log n) | O(n log² n) | O(n²) | O(1) |
| Merge Sort | O(n log n) | O(n log n) | O(n log n) | O(n) |
| Quick Sort | O(n log n) | O(n log n) | O(n²)* | O(log n) |

\* Com pivô mediana-de-três, o pior caso na prática é evitado.

---

## Análise e Conclusões

### Cenário 1 — Array Crescente
**Bubble Sort** e **Insertion Sort** se destacam para arrays já ordenados, pois realizam apenas O(n) comparações e zero trocas. **Shell Sort** (sequência de Knuth) domina para n ≥ 8192, sendo consistentemente o mais rápido nesse cenário. Quick Sort e Merge Sort apresentaram tempos superiores aos algoritmos adaptativos em arrays já ordenados.

### Cenário 2 — Array Decrescente
**Heap Sort** é o mais rápido para n pequenos (128–512). Para n maior, **Shell Sort** e **Quick Sort** se alternam na liderança. Bubble Sort e Insertion Sort sofrem seu pior caso com Bubble Sort chegando a ~9,1 ms para n=4096.

### Cenário 3 e 4 — Arrays Aleatórios
**Quick Sort** é consistentemente o mais rápido em todos os tamanhos, seguido de **Shell Sort** e **Heap Sort** que competem de perto. Os resultados entre os cenários 3 e 4 são muito similares, indicando que repetições de valores não impactam significativamente o desempenho com pivô mediana-de-três.


### Recomendações Práticas
| Situação | Recomendação |
|----------|--------------|
| Array pequeno (n ≤ 64) | Insertion Sort |
| Array já ordenado ou quase ordenado | Insertion Sort / Shell Sort |
| Uso geral (caso aleatório) | Quick Sort (pivô mediana-de-três) |
| Estabilidade necessária | Merge Sort |
| Memória limitada (in-place) | Heap Sort ou Shell Sort |
| Pouco recomendados para grandes volumes de dados devido à complexidade O(n²) | Bubble Sort, Selection Sort |

## Limitações

Os algoritmos Bubble Sort, Insertion Sort e Selection Sort não foram executados para tamanhos acima de 4096 elementos devido ao custo computacional O(n²), que tornaria o tempo de execução excessivamente elevado.
