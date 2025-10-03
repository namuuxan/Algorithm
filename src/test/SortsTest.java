package test;

import main.Sorts;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SortsTest {
    @Test
    public void testInsertionSort() {
        int[] arr = {12,3,7,9,14,6,11,2};
        Sorts.insertionSort(arr);
        assertArrayEquals(new int[]{2,3,6,7,9,11,12,14}, arr);
    }

    @Test
    public void testMergeSort() {
        int[] arr = {12,3,7,9,14,6,11,2};
        int[] sorted = Sorts.mergeSort(arr);
        assertArrayEquals(new int[]{2,3,6,7,9,11,12,14}, sorted);
    }
}