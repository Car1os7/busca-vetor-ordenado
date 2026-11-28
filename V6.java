public class V6 {

    public static int buscaV6(int[] v, int n, int x) {
        if (n == 0) {
            return -1;
        }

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

        return v[ini] == x ? ini : -1;
    }

}