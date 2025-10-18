package edu.miu.cs489;

/**
 * Simple component that flattens a 2-D int array into a 1-D int array.
 */
public class ArrayFlattener {

    /**
     * Flattens a two-dimensional int array into a one-dimensional array.
     * Returns null if the input is null. Null inner arrays are skipped.
     */
    public int[] flattenArray(int[][] input) {
        if (input == null) return null;

        int total = 0;
        for (int[] row : input) {
            if (row != null) total += row.length;
        }

        int[] out = new int[total];
        int idx = 0;
        for (int[] row : input) {
            if (row == null) continue;
            for (int v : row) {
                out[idx++] = v;
            }
        }
        return out;
    }

    // Simple CLI demo
    public static void main(String[] args) {
        ArrayFlattener f = new ArrayFlattener();
        int[][] sample = {{1, 3}, {0}, {4, 5, 9}};
        int[] out = f.flattenArray(sample);
        if (out == null) {
            System.out.println("null");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < out.length; i++) {
            if (i > 0) sb.append(",");
            sb.append(out[i]);
        }
        sb.append("]");
        System.out.println(sb.toString());
    }
}

