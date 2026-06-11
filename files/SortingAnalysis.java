import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

public class SortingAnalysis {

    // 1.  ALGORITMOS DE ORDENAÇÃO

    /** Bubble Sort  —  O(n²) médio/pior, O(n) melhor */
    static void bubbleSort(long[] a) {
        int n = a.length;

        for (int i = 0; i < n - 1; i++) {

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {

                if (a[j] > a[j + 1]) {
                    swap(a, j, j + 1);
                    swapped = true;
                }
            }

            if (!swapped)
                break;
        }
    }

    /** Insertion Sort  —  O(n²) médio/pior, O(n) melhor */
    static void insertionSort(long[] a) {
        for (int i = 1; i < a.length; i++) {
            long key = a[i];
            int j = i - 1;
            while (j >= 0 && a[j] > key) {
                a[j + 1] = a[j]; j--;
            }
            a[j + 1] = key;
        }
    }

    /** Selection Sort  —  O(n²) em todos os casos */
    static void selectionSort(long[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++)
                if (a[j] < a[min])
                    min = j;
            swap(a, i, min);
        }
    }

    /** Heap Sort  —  O(n log n) em todos os casos, in-place */
    static void heapSort(long[] a) {
        int n = a.length;
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(a, n, i);
        for (int i = n - 1; i > 0; i--) {
            swap(a, 0, i); heapify(a, i, 0);
        }
    }

    private static void heapify(long[] a, int n, int i) {
        int largest = i, l = 2 * i + 1, r = 2 * i + 2;
        if (l < n && a[l] > a[largest])
            largest = l;
        if (r < n && a[r] > a[largest])
            largest = r;
        if (largest != i) {
            swap(a, i, largest); heapify(a, n, largest);
        }
    }

    /** Shell Sort  —  usa sequência Knuth (1, 4, 13, 40, ...) */
    static void shellSort(long[] a) {
        int n = a.length;
        // Sequência de Knuth
        int gap = 1;
        while (gap < n / 3)
            gap = 3 * gap + 1;
        while (gap >= 1) {
            for (int i = gap; i < n; i++) {
                long tmp = a[i]; int j = i;
                while (j >= gap && a[j - gap] > tmp) {
                    a[j] = a[j - gap]; j -= gap;
                }
                a[j] = tmp;
            }
            gap /= 3;
        }
    }

    /** Merge Sort  —  O(n log n) em todos os casos, estável, O(n) espaço */
    static void mergeSort(long[] a, int l, int r) {
        if (l >= r) return;
        int m = (l + r) >>> 1;
        mergeSort(a, l, m);
        mergeSort(a, m + 1, r);
        merge(a, l, m, r);
    }

    private static void merge(long[] a, int l, int m, int r) {
        long[] tmp = Arrays.copyOfRange(a, l, r + 1);
        int i = 0, j = m - l + 1, k = l;
        int len1 = m - l + 1, len2 = r - m;
        while (i < len1 && j < len1 + len2)
            a[k++] = (tmp[i] <= tmp[j]) ? tmp[i++] : tmp[j++];
        while (i < len1) a[k++] = tmp[i++];
        while (j < len1 + len2) a[k++] = tmp[j++];
    }

    /**
     * Quick Sort com pivô mediana-de-três.
     * Evita pior caso em arrays já ordenados.
     */
    static void quickSort(long[] a, int lo, int hi) {
        if (hi - lo < 1) return;
        if (hi - lo == 1) {
            if (a[lo] > a[hi])
                swap(a, lo, hi);
            return;
        }

        // Mediana de três
        int mid = (lo + hi) >>> 1;
        if (a[lo] > a[mid])
            swap(a, lo, mid);
        if (a[lo] > a[hi])
            swap(a, lo, hi);
        if (a[mid] > a[hi])
            swap(a, mid, hi);

        // Coloca pivô em hi-1
        swap(a, mid, hi - 1);
        long pivot = a[hi - 1];

        int i = lo, j = hi - 1;
        while (true) {
            while (i < hi - 1 && a[++i] < pivot);
            while (j > lo && a[--j] > pivot);
            if (i >= j) break;
            swap(a, i, j);
        }
        swap(a, i, hi - 1);
        quickSort(a, lo, i - 1);
        quickSort(a, i + 1, hi);
    }

    private static void swap(long[] a, int i, int j) {
        long t = a[i]; a[i] = a[j]; a[j] = t;
    }


    // 2.  GERADORES DE ARRAYS

    static long[] genAscending(int n) {
        long[] a = new long[n];
        for (int i = 0; i < n; i++)
            a[i] = i + 1;
        return a;
    }

    static long[] genDescending(int n) {
        long[] a = new long[n];
        for (int i = 0; i < n; i++)
            a[i] = n - i;
        return a;
    }

    static long[] genRandomUnique(int n, Random rng) {
        long[] a = genAscending(n);
        // Fisher-Yates
        for (int i = n - 1; i > 0; i--) {
            int j = rng.nextInt(i + 1);
            long t = a[i]; a[i] = a[j]; a[j] = t;
        }
        return a;
    }

    static long[] genRandomRepeated(int n, Random rng) {
        long[] a = new long[n];
        for (int i = 0; i < n; i++)
            a[i] = rng.nextInt(n / 2 + 1) + 1;
        return a;
    }

    // 3.  ESTATÍSTICAS — MÉDIA FILTRADA

    /**
     * Calcula a média filtrada de um conjunto de tempos:
     * 1. Média aritmética
     * 2. Variância amostral e desvio padrão
     * 3. Descarta valores fora de [média - dp, média + dp]
     * 4. Retorna média dos valores restantes
     */
    static class Stats {
        double mean;
        double variance;
        double stdDev;
        double filteredMean;
    }

    static Stats filteredMean(long[] times) {
        int n = times.length;

        double mean = 0;
        for (long t : times)
            mean += t;
        mean /= n;

        double var = 0;
        for (long t : times)
            var += (t - mean) * (t - mean);

        if (n > 1)
            var /= (n - 1);
        else
            var = 0;

        double sd = Math.sqrt(var);

        double lo = mean - sd;
        double hi = mean + sd;

        long sum = 0;
        int cnt = 0;

        for (long t : times) {
            if (t >= lo && t <= hi) {
                sum += t;
                cnt++;
            }
        }

        Stats stats = new Stats();

        stats.mean = mean;
        stats.variance = var;
        stats.stdDev = sd;
        stats.filteredMean = cnt > 0
                ? (double) sum / cnt
                : mean;

        return stats;
    }

    // 4.  INTERFACE FUNCIONAL PARA SORTER

    static boolean isSorted(long[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i] < a[i - 1])
                return false;
        }
        return true;
    }

    @FunctionalInterface
    interface Sorter { void sort(long[] arr); }

    /** Copia o array original, executa o sort e retorna o tempo em ns. */
    static long timeSort(Sorter sorter, long[] original) {
        long[] copy = Arrays.copyOf(original, original.length);
        long start = System.nanoTime();
        sorter.sort(copy);
        if (!isSorted(copy))
            throw new RuntimeException("Erro de ordenação");
        return System.nanoTime() - start;
    }

    static void gerarReadme(
            double[][][] results,
            int[] sizes,
            String[] scenarioNames,
            String[] algNames
    ) throws IOException {

        FileWriter md = new FileWriter("RESULTADOS.md");

        md.write("# Resultados dos Benchmarks\n\n");

        for (int sc = 0; sc < scenarioNames.length; sc++) {

            md.write("## " + scenarioNames[sc] + "\n\n");

            md.write("| n |");
            for (String alg : algNames) {
                md.write(" " + alg + " |");
            }
            md.write("\n");

            md.write("|---|");
            for (int i = 0; i < algNames.length; i++) {
                md.write("---|");
            }
            md.write("\n");

            for (int si = 0; si < sizes.length; si++) {

                md.write("| " + sizes[si] + " |");

                for (int ai = 0; ai < algNames.length; ai++) {

                    if (results[sc][si][ai] < 0) {
                        md.write(" N/A |");
                    } else {
                        md.write(" " +
                                String.format("%.0f", results[sc][si][ai]) +
                                " |");
                    }
                }

                md.write("\n");
            }

            md.write("\n\n");
        }

        md.close();
    }

    // 5.  MAIN

    public static void main(String[] args) {
        final int RUNS = 10;
        // Algoritmos O(n²) não serão executados para n > este limite
        final int MAX_QUADRATIC = 4096;

        int[] sizes = { 128, 256, 512, 1024, 2048, 4096, 8192, 16384, 32768, 65536 };

        String[] scenarioNames = {
            "Cenário 1 — Crescente (sem repetições)",
            "Cenário 2 — Decrescente (sem repetições)",
            "Cenário 3 — Aleatório (sem repetições)",
            "Cenário 4 — Aleatório (com repetições)"
        };

        String[] algNames = {
            "Bubble Sort", "Insertion Sort", "Selection Sort",
            "Heap Sort",   "Shell Sort",     "Merge Sort",    "Quick Sort"
        };

        Random rng = new Random(42L);

        // Associa cada algoritmo ao seu Sorter
        Sorter[] sorters = {
            a -> bubbleSort(a),
            a -> insertionSort(a),
            a -> selectionSort(a),
            a -> heapSort(a),
            a -> shellSort(a),
            a -> mergeSort(a, 0, a.length - 1),
            a -> quickSort(a, 0, a.length - 1)
        };

        // results[scenario][sizeIndex][algIndex]
        double[][][] results = new double[4][sizes.length][7];

        for (int sc = 0; sc < 4; sc++) {
            System.out.println("\n" + "=".repeat(90));
            System.out.println(scenarioNames[sc]);
            System.out.println("=".repeat(90));

            // Cabeçalho
            System.out.printf("%-8s", "n");
            for (String a : algNames) System.out.printf(" %15s", a);
            System.out.println();
            System.out.println("-".repeat(90));

            for (int si = 0; si < sizes.length; si++) {
                int n = sizes[si];

                // Gera array base para o cenário
                long[] base = switch (sc) {
                    case 0 -> genAscending(n);
                    case 1 -> genDescending(n);
                    case 2 -> genRandomUnique(n, rng);
                    default -> genRandomRepeated(n, rng);
                };

                System.out.printf("%-8d", n);

                for (int ai = 0; ai < 7; ai++) {
                    boolean isQuadratic = ai < 3; // Bubble, Insertion, Selection
                    if (isQuadratic && n > MAX_QUADRATIC) {
                        results[sc][si][ai] = -1; // N/A
                        System.out.printf(" %15s", "N/A");
                        continue;
                    }

                    for (int warm = 0; warm < 5; warm++) {
                        timeSort(sorters[ai], base);
                    }

                    long[] times = new long[RUNS];
                    for (int r = 0; r < RUNS; r++)
                        times[r] = timeSort(sorters[ai], base);

                    Stats stats = filteredMean(times);

                    results[sc][si][ai] = stats.filteredMean;
                    System.out.printf(" %15.0f", results[sc][si][ai]);
                }
                System.out.println();
            }
        }
        try {
            gerarReadme(results, sizes, scenarioNames, algNames);
            System.out.println("\nArquivo RESULTADOS.md gerado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
