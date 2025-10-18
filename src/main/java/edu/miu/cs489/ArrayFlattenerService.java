package edu.miu.cs489;

/**
 * Represents a remote/unavailable service that flattens a 2-D array.
 */
public interface ArrayFlattenerService {
    /**
     * Flattens a 2-D nested int array into a 1-D int array.
     * Implementations may return null for null input.
     */
    int[] flattenArray(int[][] input);
}

