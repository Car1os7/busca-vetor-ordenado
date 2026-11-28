public class V3 {

    public static int buscaV3(int[] v, int n, int x) {
        if (n == 0 || x > v[n - 1]) {
            return -1;
        }

        int passo = (int) Math.sqrt(n);
        int i = 0;

        while (i + passo < n && v[i + passo] <= x) {
            i = i + passo;
        }

        while (v[i] < x) {
            i++;
        }

        if (v[i] == x) {
            return i;
        }

        return -1;
    }

}