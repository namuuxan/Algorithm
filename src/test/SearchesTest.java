package test;

import main.Searches;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SearchesTest {
    @Test
    public void testBinarySearchFound() {
        int[] arr = {1,2,3,4,5,6,7,8};
        assertEquals(4, Searches.recursiveBinarySearch(arr, 5));
    }

    @Test
    public void testBinarySearchNotFound() {
        int[] arr = {1,2,3,4};
        assertEquals(-1, Searches.recursiveBinarySearch(arr, 10));
    }

    @Test
    public void testMaxDivideAndConquer() {
        int[] arr = {3,7,2,9,4};
        assertEquals(9, Searches.maxDivideAndConquer(arr));
    }
}