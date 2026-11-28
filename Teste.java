import java.util.Arrays;
import java.util.Locale;

public class Teste {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Uso: java Teste 0 (ou 1, 2, 3, 4, 5, 6)");
            return;
        }
        Busca busca;
        switch (args[0]) {
            case "0": busca = V0::buscaV0; break;
            case "1": busca = V1::buscaV1; break;
            case "2": busca = V2::buscaV2; break;
            case "3": busca = V3::buscaV3; break;
            case "4": busca = V4::buscaV4; break;
            case "5": busca = V5::buscaV5; break;
            case "6": busca = V6::buscaV6; break;
            default: System.out.println("Informe uma versao de 0 a 6."); return;
        }
        executar("V" + args[0], busca, Arrays.copyOfRange(args, 1, args.length));
    }

    private static final int[] TAMANHOS = {10000, 50000, 100000, 500000, 1000000};
    private static final int BUSCAS = 1000;
    private static final int RODADAS = 5;
    private static final int AQUECIMENTO = 2;
    private static volatile long resultadoConsumido;

    @FunctionalInterface
    interface Busca {
        int executar(int[] v, int n, int x);
    }

    private static long medir(Busca busca, int[] v, int[] alvos, long esperado) {
        long soma = 0;
        long inicio = System.nanoTime();
        for (int x : alvos) {
            soma += busca.executar(v, v.length, x);
        }
        long fim = System.nanoTime();
        // Consome e verifica o resultado fora do intervalo medido.
        resultadoConsumido = soma;
        if (soma != esperado) {
            throw new IllegalStateException("Resultado de busca incorreto.");
        }
        return fim - inicio;
    }

    static void executar(String versao, Busca busca, String[] args) {
        String cenario = args.length == 0 ? "ausente" : args[0];
        if (!Arrays.asList("ausente", "inicio", "meio", "fim", "acima").contains(cenario)) {
            throw new IllegalArgumentException("Cenarios: ausente, inicio, meio, fim, acima");
        }
        if (busca.executar(new int[0], 0, 0) != -1) {
            throw new IllegalStateException("Falha no vetor vazio.");
        }
        System.out.println("Versao: " + versao + " | Cenario: " + cenario);
        System.out.println("1000 buscas por rodada | 5 rodadas | mediana | 2 aquecimentos");
        System.out.printf("%10s %18s %18s %18s%n", "N", "ns/rodada", "ms/rodada", "ns/busca");
        for (int n : TAMANHOS) {
            int[] v = new int[n];
            for (int i = 0; i < n; i++) v[i] = i * 2;
            int[] alvos = new int[BUSCAS];
            long esperado = 0;
            // Mesma sequencia deterministica de alvos para todas as versoes.
            for (int k = 0; k < BUSCAS; k++) {
                int deslocamento = k % 32;
                switch (cenario) {
                    case "inicio": alvos[k] = 2 * deslocamento; break;
                    case "meio": alvos[k] = 2 * (n / 2 + deslocamento); break;
                    case "fim": alvos[k] = 2 * (n - 1 - deslocamento); break;
                    case "acima": alvos[k] = 2 * n + deslocamento; break;
                    default: alvos[k] = 2 * (n - 1 - deslocamento) - 1; break;
                }
                // Vetor contem apenas numeros pares, sem duplicatas.
                int x = alvos[k];
                int resposta = (x % 2 == 0 && x / 2 < n) ? x / 2 : -1;
                if (busca.executar(v, n, x) != resposta) {
                    throw new IllegalStateException("Falha em n=" + n + ", x=" + x);
                }
                esperado += resposta;
            }
            for (int r = 0; r < AQUECIMENTO; r++) medir(busca, v, alvos, esperado);
            long[] tempos = new long[RODADAS];
            for (int r = 0; r < RODADAS; r++) tempos[r] = medir(busca, v, alvos, esperado);
            Arrays.sort(tempos);
            long mediana = tempos[RODADAS / 2];
            System.out.printf(Locale.US, "%10d %18d %18.6f %18.3f%n",
                n, mediana, mediana / 1_000_000.0, mediana / (double) BUSCAS);
        }
    }
}
