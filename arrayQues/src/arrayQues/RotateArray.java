package arrayQues;

import java.util.*;
public class RotateArray {
    public static void rotateClockwise(int[] arr) {
        if (arr.length <= 1)
        	return;

        int lastElement = arr[arr.length - 1];

        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = lastElement;
    }
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        rotateClockwise(arr1);
        System.out.println(Arrays.toString(arr1)); 
        int[] arr2 = {9, 8, 7, 6, 4, 2, 1, 3};
        rotateClockwise(arr2);
        System.out.println(Arrays.toString(arr2)); 
    }
}

