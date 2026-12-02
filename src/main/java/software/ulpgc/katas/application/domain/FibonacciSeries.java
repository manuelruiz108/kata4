package software.ulpgc.katas.domain;

public class FibonacciSeries {
    public static int[] calculate(int n) {
        if (n < 0 || n > 46) {
            throw new IllegalArgumentException("El parámetro 'n' debe estar entre 0 y 46");
        }
        int[] result = new int[n];
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i++) {
            result[i] = a;
            a = b;
            b += result[i];
        }
        return result;
    }
}