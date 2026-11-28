public class V1 {

    public static int buscaV1(int[] v, int n, int x) {
        int pos = -1;

        for (int i = 0; i < n; i++) {
            if (v[i] == x) {
                pos = i;
            }
        }

        return pos;
    }

}