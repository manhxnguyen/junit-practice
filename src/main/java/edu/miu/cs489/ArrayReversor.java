package edu.miu.cs489;

/**
 * Component that reverses a 2-D nested array by delegating flattening to
 * an external ArrayFlattenerService, then reversing the flattened result.
 */
public class ArrayReversor {

    private final ArrayFlattenerService flattenerService;

    public ArrayReversor(ArrayFlattenerService flattenerService) {
        this.flattenerService = flattenerService;
    }

    /**
     * Flattens the input via the injected ArrayFlattenerService, then returns
     * a new array containing the flattened elements in reverse order.
     * If the service returns null, this method returns null.
     */
    public int[] reverseArray(int[][] input) {
        int[] flat = flattenerService.flattenArray(input);
        if (flat == null) return null;
        int n = flat.length;
        int[] out = new int[n];
        for (int i = 0; i < n; i++) {
            out[i] = flat[n - 1 - i];
        }
        return out;
    }

    // Optional CLI demo
    public static void main(String[] args) {
        // Simple local flattener implementation for demo purposes
        ArrayFlattenerService local = new ArrayFlattenerService() {
            @Override
            public int[] flattenArray(int[][] input) {
                if (input == null) return null;
                int total = 0;
                for (int[] row : input) if (row != null) total += row.length;
                int[] out = new int[total];
                int idx = 0;
                for (int[] row : input) if (row != null) for (int v : row) out[idx++] = v;
                return out;
            }
        };
        ArrayReversor r = new ArrayReversor(local);
        int[][] sample = {{1,3},{0},{4,5,9}};
        int[] reversed = r.reverseArray(sample);
        if (reversed == null) {
            System.out.println("null");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < reversed.length; i++) {
                if (i > 0) sb.append(',');
                sb.append(reversed[i]);
            }
            sb.append(']');
            System.out.println(sb.toString());
        }
    }
}

