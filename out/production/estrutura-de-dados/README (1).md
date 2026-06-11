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
| 128 | 3.700 | 4.750 | 36.863 | 11.633 | 12.083 | 18.225 | **16.214** |
| 256 | 4.638 | **6.500** | 53.938 | 15.889 | 22.550 | 13.460 | 4.522 |
| 512 | **9.263** | 12.800 | 24.250 | 36.971 | 52.975 | 26.313 | 9.925 |
| 1024 | **17.357** | 23.943 | 122.780 | 105.350 | 30.763 | 56.314 | 22.878 |
| 2048 | **37.688** | 52.000 | 322.933 | 97.575 | 32.275 | 80.100 | 20.656 |
| 4096 | **69.438** | 100.063 | 1.145.786 | 199.125 | 49.986 | 139.714 | 20.038 |
| 8192 | N/A | N/A | N/A | 401.683 | **15.029** | 177.200 | 49.743 |
| 16384 | N/A | N/A | N/A | 720.267 | **29.300** | 370.457 | 90.775 |
| 32768 | N/A | N/A | N/A | 1.467.383 | **69.350** | 815.700 | 205.413 |
| 65536 | N/A | N/A | N/A | 3.394.411 | **147.288** | 2.407.822 | 565.757 |

### Tabela 2 — Cenário 2: Decrescente (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 26.978 | 15.238 | 20.938 | **1.411** | 18.883 | 24.611 | 18.071 |
| 256 | 80.583 | 48.267 | 42.520 | **2.700** | 4.057 | 12.144 | 10.371 |
| 512 | 143.638 | 242.175 | 181.000 | **6.750** | 9.300 | 22.538 | 11.644 |
| 1024 | 676.257 | 297.150 | 795.714 | 39.129 | 74.150 | 39.180 | **7.175** |
| 2048 | 2.380.914 | 292.029 | 3.447.657 | 72.463 | 14.633 | 81.380 | **15.440** |
| 4096 | 9.176.656 | 1.076.200 | 12.340.383 | 150.063 | **24.963** | 149.638 | 30.100 |
| 8192 | N/A | N/A | N/A | 318.000 | 52.389 | 334.200 | **61.925** |
| 16384 | N/A | N/A | N/A | 675.333 | 130.400 | 714.671 | **133.038** |
| 32768 | N/A | N/A | N/A | 1.416.375 | **264.522** | 1.150.567 | 283.467 |
| 65536 | N/A | N/A | N/A | 2.974.757 | **538.400** | 1.639.857 | 612.825 |

### Tabela 3 — Cenário 3: Aleatório (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 3.400 | 700 | 12.100 | 1.300 | **700** | 2.200 | 900 |
| 256 | 16.078 | 2.956 | 45.900 | 2.900 | 1.800 | 5.788 | **2.067** |
| 512 | 149.514 | 11.363 | 185.789 | 6.750 | **4.925** | 9.967 | 4.333 |
| 1024 | 558.325 | 38.783 | 745.300 | 23.825 | 27.556 | 22.067 | **9.222** |
| 2048 | 1.713.050 | 140.544 | 3.042.178 | 83.583 | 73.800 | 80.600 | **54.063** |
| 4096 | 6.551.622 | 536.438 | 12.059.878 | 207.011 | 184.989 | 219.300 | **158.144** |
| 8192 | N/A | N/A | N/A | 488.711 | 408.756 | 490.963 | **370.113** |
| 16384 | N/A | N/A | N/A | 1.048.811 | 920.000 | 1.103.150 | **847.511** |
| 32768 | N/A | N/A | N/A | 2.336.767 | 2.083.400 | 2.332.450 | **1.827.767** |
| 65536 | N/A | N/A | N/A | 5.016.057 | 4.514.263 | 5.545.978 | **3.870.783** |

### Tabela 4 — Cenário 4: Aleatório (com repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 3.575 | **700** | 12.283 | 1.300 | **700** | 2.200 | 800 |
| 256 | 15.117 | 2.714 | 50.271 | 2.700 | 1.600 | 4.811 | **1.822** |
| 512 | 154.557 | 10.822 | 186.238 | 6.800 | **4.838** | 10.000 | 4.978 |
| 1024 | 566.083 | 37.275 | 745.189 | 27.675 | 29.600 | 21.814 | **8.622** |
| 2048 | 1.690.175 | 142.744 | 3.008.157 | 82.950 | 72.350 | 73.422 | **60.967** |
| 4096 | 6.737.625 | 536.313 | 12.140.311 | 210.433 | 182.314 | 213.044 | **152.778** |
| 8192 | N/A | N/A | N/A | 485.043 | 409.317 | 481.778 | **369.211** |
| 16384 | N/A | N/A | N/A | 1.045.688 | 965.838 | 1.081.913 | **800.833** |
| 32768 | N/A | N/A | N/A | 2.293.800 | 2.121.038 | 2.966.689 | **2.292.529** |
| 65536 | N/A | N/A | N/A | 5.526.014 | 4.643.211 | 6.309.071 | **3.851.657** |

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
**Bubble Sort** e **Insertion Sort** se destacam para arrays já ordenados, pois realizam apenas O(n) comparações e zero trocas. **Shell Sort** (sequência de Knuth) domina para n ≥ 8192, sendo consistentemente o mais rápido nesse cenário. Quick Sort e Merge Sort apresentam overhead de recursão desnecessário quando o array já está ordenado.

### Cenário 2 — Array Decrescente
**Heap Sort** é o mais rápido para n pequenos (128–512). Para n maior, **Shell Sort** e **Quick Sort** se alternam na liderança. Bubble Sort e Insertion Sort sofrem seu pior caso com Bubble Sort chegando a ~9,1 ms para n=4096.

### Cenário 3 e 4 — Arrays Aleatórios
**Quick Sort** é consistentemente o mais rápido em todos os tamanhos, seguido de **Shell Sort** e **Heap Sort** que competem de perto. Os resultados entre os cenários 3 e 4 são muito similares, indicando que repetições de valores não impactam significativamente o desempenho com pivô mediana-de-três.

### Observação sobre os tempos em Java vs. estimativas anteriores
Os tempos medidos em Java são significativamente menores que as estimativas em Python, devido à JIT compilation (HotSpot), que otimiza o bytecode em tempo de execução para código nativo. Isso é esperado e esperável.

### Recomendações Práticas
| Situação | Recomendação |
|----------|--------------|
| Array pequeno (n ≤ 64) | Insertion Sort |
| Array já ordenado ou quase ordenado | Insertion Sort / Shell Sort |
| Uso geral (caso aleatório) | Quick Sort (pivô mediana-de-três) |
| Estabilidade necessária | Merge Sort |
| Memória limitada (in-place) | Heap Sort ou Shell Sort |
| **Nunca usar em produção** | Bubble Sort, Selection Sort |
