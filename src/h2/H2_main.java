package h2;

import java.util.Arrays;

public class H2_main {

    public static int[] change(int[] a, int[] b, int start, int end) {
        if (end <= start) {
            return new int[0];
        }

        if (Arrays.compare(a, b) != 0) {
            return Arrays.copyOf(a, a.length);
        }

        int[] copy = Arrays.copyOf(a, a.length);
        Arrays.sort(copy);
        return Arrays.copyOfRange(copy, start, end);
    }

    public static void main(String[] args) {
        int[] x1 = {2, 7, 1, 9};
        int[] y1 = {5, 6, 7};
        System.out.println(Arrays.toString(change(x1, y1, 2, 4)));

        int[] x2 = {2, 7, 1, 9};
        int[] y2 = {2, 7, 1, 9};
        System.out.println(Arrays.toString(change(x2, y2, 2, 4)));

        int[] x3 = {2, 7, 1, 9};
        int[] y3 = {2, 7, 1, 9};
        System.out.println(Arrays.toString(change(x3, y3, 3, 2)));
    }
}
