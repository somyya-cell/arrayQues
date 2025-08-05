package arrayQues;

import java.util.*;

public class ChocolateDistribution {
    public static int findMinDifference(int[] arr, int m) {
        if (arr == null || arr.length < m) return -1;

        Arrays.sort(arr);
        int minDiff = Integer.MAX_VALUE;

        for (int i = 0; i <= arr.length - m; i++) {
            int diff = arr[i + m - 1] - arr[i];
            minDiff = Math.min(minDiff, diff);
        }

        return minDiff;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, 1, 9, 56, 7, 9, 12};
        int m = 5;
        System.out.println(findMinDifference(arr, m)); // Output: 6
    }
}

