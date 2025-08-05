package arrayQues;

public class maxSubarray {
		    public static int MaxSubarraySum(int[] arr) {
	        int maxSum = arr[0];
	        int currentSum = arr[0];

	        for (int i = 1; i < arr.length; i++) {
	        	currentSum = Math.max(arr[i], currentSum + arr[i]);//Adds the current element to the running sum of the previous subarray
	            maxSum = Math.max(maxSum, currentSum);//consider the max value
	        }
	        return maxSum;
	    }
	    public static void main(String[] args) {
	        int[] arr1 = { 7, -1, 2, 3};
	        int[] arr2 = {-2, -4};
	        
	        System.out.println("Max sum in arr1: " + MaxSubarraySum(arr1)); 
	        System.out.println("Max sum in arr2: " + MaxSubarraySum(arr2)); 
	    }
	}

	