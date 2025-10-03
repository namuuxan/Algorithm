package main;

public class Searches {
    public static int recursiveBinarySearch(int[] arr, int target) {
        return rbs(arr, target, 0, arr.length - 1);
    }

    private static int rbs(int[] arr, int target, int lo, int hi) {
        if (lo > hi) return -1;
        int mid = (lo + hi) / 2;
        if (arr[mid] == target) return mid;
        if (arr[mid] < target) return rbs(arr, target, mid + 1, hi);
        else return rbs(arr, target, lo, mid - 1);
    }

    public static int maxDivideAndConquer(int[] A) {
        if (A == null || A.length == 0)
            throw new IllegalArgumentException("Жагсаалт хоосон байна");
        return maxRec(A, 0, A.length - 1);
    }

    private static int maxRec(int[] A, int lo, int hi) {
        if (lo == hi) return A[lo];
        int mid = (lo + hi) / 2;
        return Math.max(maxRec(A, lo, mid), maxRec(A, mid + 1, hi));
    }
}