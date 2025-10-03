package test;

import static org.junit.Assert.*;

import org.junit.Test;
import main.Binary;

public class BinaryTest {
    @Test
    public void testFound() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        assertEquals(4, Binary.binarySearch(arr, 5));
    }

    @Test
    public void testNotFound() {
        int[] arr = {1, 2, 3, 4};
        assertEquals(-1, Binary.binarySearch(arr, 10));
    }

    @Test
    public void testFirstElement() {
        int[] arr = {2, 4, 6, 8};
        assertEquals(0, Binary.binarySearch(arr, 2));
    }

    @Test
    public void testLastElement() {
        int[] arr = {2, 4, 6, 8};
        assertEquals(3, Binary.binarySearch(arr, 8));
    }
}