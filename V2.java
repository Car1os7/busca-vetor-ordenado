public class V2 {

    public static int buscaV2(int[] v, int n, int x) {
        if (n == 0 || x > v[n - 1]) {
            return -1;
        }

        int i = 0;

        while (v[i] < x) {
            i++;
        }

        if (v[i] == x) {
            return i;
        }

        return -1;
    }

}