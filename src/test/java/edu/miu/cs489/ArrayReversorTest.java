package edu.miu.cs489;

import org.junit.Test;
import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.argThat;

import java.util.Arrays;

public class ArrayReversorTest {

    @Test
    public void testReverseArray_validNestedArray() {
        // Arrange
        ArrayFlattenerService mockService = mock(ArrayFlattenerService.class);
        int[][] input = {{1, 3}, {0}, {4, 5, 9}};
        int[] flattened = {1, 3, 0, 4, 5, 9};
        when(mockService.flattenArray(any())).thenReturn(flattened);

        ArrayReversor reversor = new ArrayReversor(mockService);

        // Act
        int[] result = reversor.reverseArray(input);

        // Assert
        int[] expected = {9, 5, 4, 0, 3, 1};
        assertArrayEquals(expected, result);

        // Verify the service was invoked with the expected input (by deep equality)
        verify(mockService).flattenArray(argThat(arr -> Arrays.deepEquals(arr, input)));
    }

    @Test
    public void testReverseArray_nullInput() {
        // Arrange
        ArrayFlattenerService mockService = mock(ArrayFlattenerService.class);
        when(mockService.flattenArray(null)).thenReturn(null);

        ArrayReversor reversor = new ArrayReversor(mockService);

        // Act
        int[] result = reversor.reverseArray(null);

        // Assert
        assertNull(result);

        // Verify the service was invoked with null
        verify(mockService).flattenArray(null);
    }
}

