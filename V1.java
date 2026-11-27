import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

public class V1 {
    private static volatile long resultado;

    public static int buscaV1(int[] v, int n, int x) {
        for (int i = 0; i < n; i++) {
            if (v[i] == x) { return i; }
        }
        return -1;
    }

    // Mede um lote de buscas e preserva o resultado para a JVM.
    private static long medir(int[] v, int[] consultas) {
        long soma = 0;
        long inicio = System.nanoTime();
        for (int x : consultas) {
            soma += buscaV1(v, v.length, x);
        }
        long fim = System.nanoTime();
        resultado = soma;
        if (resultado != -consultas.length) {
            throw new IllegalStateException("Falha na busca");
        }
        return fim - inicio;
    }

    public static void main(String[] args) {
        int[] tamanhos = {10000, 50000, 100000, 500000, 1000000};
        int repeticoes = 1000;
        int rodadas = 5;

        // Valida buscas presentes, ausentes e em vetor vazio.
        int[] exemplo = {0, 2, 4, 6};
        if (buscaV1(exemplo, 4, 4) != 2 ||
            buscaV1(exemplo, 4, 3) != -1 ||
            buscaV1(exemplo, 4, 8) != -1 ||
            buscaV1(new int[0], 0, 0) != -1) {
            throw new IllegalStateException("Falha na validacao");
        }

        System.out.println("Teste empirico - V1");
        System.out.println("1000 buscas por rodada; mediana de 5 rodadas");
        System.out.println("Tamanho | Tempo por busca (ns) | Tempo por busca (ms)");

        for (int n : tamanhos) {
            int[] v = new int[n];
            for (int i = 0; i < n; i++) {
                v[i] = i * 2;
            }

            // Mesmas consultas em todas as versoes: valores ausentes
            // proximos do fim, sem ultrapassar o maior valor do vetor.
            int[] consultas = new int[repeticoes];
            Random aleatorio = new Random(2026L + n);
            for (int i = 0; i < repeticoes; i++) {
                consultas[i] = 2 * n - 3 - 2 * aleatorio.nextInt(16);
            }

            // Aquecimento (fora da medicao).
            for (int r = 0; r < 2; r++) {
                medir(v, consultas);
            }

            // Medicao: sem criar vetores ou imprimir durante as buscas.
            long[] tempos = new long[rodadas];
            for (int r = 0; r < rodadas; r++) {
                tempos[r] = medir(v, consultas);
            }
            Arrays.sort(tempos);
            double ns = tempos[rodadas / 2] / (double) repeticoes;
            System.out.printf(Locale.ROOT, "%7d | %20.2f | %20.9f%n",
                              n, ns, ns / 1000000.0);
        }
        System.out.println("Testes concluidos.");
    }
}
