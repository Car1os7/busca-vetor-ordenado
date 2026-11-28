public class V5 {

    public static int buscaV5(int[] v, int n, int x) {
        int ini = 0;
        int fim = n - 1;

        while (ini < fim) {
            int meio = (ini + fim) / 2;

            if (v[meio] < x) {
                ini = meio + 1;
            } else {
                fim = meio;
            }
        }

        if (ini < n && v[ini] == x) {
            return ini;
        }

        return -1;
    }

}