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
> Ambiente: Python 3.12 / Intel Processor / medições com `perf_counter_ns()`.

### Tabela 1 — Cenário 1: Crescente (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 314.069 | **8.884** | 229.442 | 167.610 | 45.360 | 139.850 | 38.842 |
| 256 | 1.203.449 | **20.431** | 920.129 | 409.143 | 105.240 | 293.244 | 85.324 |
| 512 | 5.757.466 | **47.521** | 5.188.801 | 969.863 | 305.704 | 599.209 | 247.696 |
| 1024 | 27.823.656 | **102.515** | 22.142.695 | 2.224.464 | 750.363 | 1.317.099 | 591.823 |
| 2048 | 124.838.358 | **218.540** | 90.272.767 | 4.982.603 | 1.748.618 | 2.756.737 | 1.285.084 |
| 4096 | 523.664.718 | **455.009** | 355.843.193 | 11.094.658 | 3.957.937 | 5.838.255 | 2.850.112 |
| 8192 | N/A | N/A | N/A | 24.407.536 | 8.618.940 | 12.351.361 | **6.068.298** |
| 16384 | N/A | N/A | N/A | 54.672.632 | 19.104.411 | 26.282.893 | **13.261.043** |
| 32768 | N/A | N/A | N/A | 119.686.276 | 40.807.248 | 55.606.057 | **27.823.441** |
| 65536 | N/A | N/A | N/A | 254.596.722 | **90.343.144** | 116.814.872 | 58.454.851 |

### Tabela 2 — Cenário 2: Decrescente (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 648.543 | 482.312 | 238.020 | 146.431 | 71.676 | 131.600 | **52.340** |
| 256 | 2.607.269 | 1.867.920 | 930.049 | 331.274 | 166.611 | 282.228 | **114.610** |
| 512 | 12.239.537 | 8.787.370 | 5.462.782 | 806.372 | 489.548 | 614.424 | **313.229** |
| 1024 | 57.730.459 | 39.826.738 | 22.945.874 | 1.867.831 | 1.213.629 | 1.317.797 | **771.545** |
| 2048 | 259.502.666 | 174.596.113 | 92.146.212 | 4.265.845 | 2.800.482 | 2.729.389 | **1.763.659** |
| 4096 | 1.069.158.890 | 714.929.943 | 366.497.316 | 9.759.858 | 6.364.880 | 5.833.285 | **3.936.008** |
| 8192 | N/A | N/A | N/A | 23.392.525 | 14.654.194 | **12.633.105** | 8.709.764 |
| 16384 | N/A | N/A | N/A | 51.265.053 | 31.187.883 | **26.025.027** | 19.139.222 |
| 32768 | N/A | N/A | N/A | 107.076.534 | 66.939.365 | **55.167.220** | 41.176.421 |
| 65536 | N/A | N/A | N/A | 240.051.038 | 147.111.561 | 118.798.515 | **89.081.820** |

### Tabela 3 — Cenário 3: Aleatório (sem repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 527.183 | 234.838 | 245.035 | 161.251 | 103.847 | 186.096 | **59.191** |
| 256 | 2.142.487 | 1.012.155 | 938.607 | 380.290 | 233.307 | 390.828 | **146.214** |
| 512 | 10.309.093 | 4.625.852 | 5.614.952 | 890.975 | 837.562 | 846.580 | **339.029** |
| 1024 | 47.390.946 | 21.609.914 | 22.588.657 | 2.085.086 | 2.270.615 | 1.824.533 | **901.815** |
| 2048 | 208.449.245 | 92.871.459 | 88.392.626 | 4.729.786 | 6.340.137 | 3.921.348 | **1.950.708** |
| 4096 | 858.943.730 | 386.173.775 | 362.103.532 | 10.567.882 | 19.749.139 | 8.405.588 | **4.087.927** |
| 8192 | N/A | N/A | N/A | 23.326.953 | 47.845.542 | 18.200.480 | **9.291.415** |
| 16384 | N/A | N/A | N/A | 51.946.535 | 137.657.816 | 38.708.311 | **19.337.331** |
| 32768 | N/A | N/A | N/A | 118.457.806 | 511.328.002 | 86.815.081 | **40.044.849** |
| 65536 | N/A | N/A | N/A | 258.263.949 | 1.112.894.891 | 187.375.673 | **88.571.850** |

### Tabela 4 — Cenário 4: Aleatório (com repetições)

| n | Bubble | Insertion | Selection | Heap | Shell | Merge | Quick |
|------:|------:|------:|------:|------:|------:|------:|------:|
| 128 | 494.439 | 211.926 | 241.131 | 155.479 | 99.407 | 163.647 | **64.986** |
| 256 | 2.006.464 | 951.183 | 923.395 | 378.698 | 293.083 | 366.975 | **136.506** |
| 512 | 9.506.493 | 4.345.699 | 5.036.479 | 885.051 | 633.381 | 796.187 | **330.301** |
| 1024 | 46.892.743 | 20.948.176 | 23.516.834 | 2.062.019 | 2.412.112 | 1.831.381 | **865.208** |
| 2048 | 207.854.625 | 94.227.345 | 91.551.925 | 4.844.374 | 6.622.692 | 3.963.918 | **1.933.543** |
| 4096 | 862.135.459 | 365.405.367 | 363.833.531 | 10.619.093 | 18.692.131 | 9.243.709 | **3.926.744** |
| 8192 | N/A | N/A | N/A | 24.106.262 | 45.826.756 | 18.464.202 | **8.572.178** |
| 16384 | N/A | N/A | N/A | 56.764.186 | 164.915.057 | 40.901.490 | **18.964.938** |
| 32768 | N/A | N/A | N/A | 120.889.913 | 350.797.454 | 86.242.022 | **39.337.271** |
| 65536 | N/A | N/A | N/A | 261.490.722 | 875.609.337 | 186.741.506 | **89.428.192** |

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
**Insertion Sort** domina para n ≤ 4096 por executar apenas n−1 comparações e 0 trocas.  
**Quick Sort** (pivô mediana-de-três) e **Shell Sort** (Knuth) são os melhores para n > 4096.

### Cenário 2 — Array Decrescente
Pior caso para Bubble Sort e Insertion Sort (máximo de trocas).  
**Quick Sort** e **Merge Sort** mantêm desempenho O(n log n).

### Cenário 3 e 4 — Arrays Aleatórios
**Quick Sort** é consistentemente o mais rápido (~2× mais rápido que Merge Sort).  
**Shell Sort** com sequência de divisão por 2 degrada bastante para n > 8192; a sequência de Knuth (usada neste código) resolve parcialmente o problema.

### Recomendações Práticas
| Situação | Recomendação |
|----------|--------------|
| Array pequeno (n ≤ 64) | Insertion Sort |
| Uso geral | Quick Sort (pivô mediana-de-três) |
| Estabilidade necessária | Merge Sort |
| Memória limitada (in-place) | Heap Sort ou Shell Sort |
| **Nunca usar em produção** | Bubble Sort, Selection Sort |
