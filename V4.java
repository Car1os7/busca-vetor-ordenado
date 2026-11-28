public class V4 {

    public static int buscaV4(int[] v, int n, int x) {
        int ini = 0;
        int fim = n - 1;

        while (ini <= fim) {
            int meio = (ini + fim) / 2;

            if (v[meio] == x) {
                return meio;
            } else if (v[meio] < x) {
                ini = meio + 1;
            } else {
                fim = meio - 1;
            }
        }

        return -1;
    }

}