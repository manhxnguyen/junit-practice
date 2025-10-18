package edu.miu.cs489;

import org.junit.Test;
import static org.junit.Assert.*;

public class ArrayFlattenerTest {

    private final ArrayFlattener flattener = new ArrayFlattener();

    @Test
    public void testFlattenArray_validNestedArray() {
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] expected = {1, 3, 0, 4, 5, 9};
        assertArrayEquals(expected, flattener.flattenArray(input));
    }

    @Test
    public void testFlattenArray_nullInput() {
        assertNull(flattener.flattenArray(null));
    }
}
