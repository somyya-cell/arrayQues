package arrayQues;
import java.util.*;
public class tripleSum {
		    public static boolean hasTripletWithSum(int[] arr, int target) {
	        Arrays.sort(arr); 
	        int n = arr.length;
            for (int i = 0; i < n - 2; i++) {
	            int left = i + 1;
	            int right = n - 1;
	            while (left < right) {
	                int currentSum = arr[i] + arr[left] + arr[right];
	                if (currentSum == target) {
	                    return true; 
	                } else if (currentSum < target) {
	                    left++; 
	                } else {
	                    right--; 
	                }
	            }
	        }
	        return false; 
	    }
	    public static void main(String[] args) {
	        int[] arr1 = {1, 4, 45, 6, 10, 8};
	        int target1 = 13;
	        int[] arr2 = {1, 2, 4, 3, 6, 7};
	        int target2 = 10;
	        System.out.println(hasTripletWithSum(arr1, target1)); 
	        System.out.println(hasTripletWithSum(arr2, target2)); 
	    }
	}

