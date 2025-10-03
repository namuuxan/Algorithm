package main;

import java.util.Arrays;

public class Sorts {
    public static void insertionSort(int[] A) {
        for (int i = 1; i < A.length; i++) {
            int key = A[i];
            int j = i - 1;
            while (j >= 0 && A[j] > key) {
                A[j+1] = A[j];
                j--;
            }
            A[j+1] = key;
        }
    }

    public static int[] mergeSort(int[] A) {
        if (A.length <= 1) return A.clone();
        int mid = A.length / 2;
        int[] left = mergeSort(Arrays.copyOfRange(A, 0, mid));
        int[] right = mergeSort(Arrays.copyOfRange(A, mid, A.length));
        return merge(left, right);
    }

    private static int[] merge(int[] L, int[] R) {
        int i = 0, j = 0, k = 0;
        int[] out = new int[L.length + R.length];
        while (i < L.length && j < R.length) {
            if (L[i] <= R[j]) out[k++] = L[i++];
            else out[k++] = R[j++];
        }
        while (i < L.length) out[k++] = L[i++];
        while (j < R.length) out[k++] = R[j++];
        return out;
    }
}

