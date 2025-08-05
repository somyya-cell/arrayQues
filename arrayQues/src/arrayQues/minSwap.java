package arrayQues;

public class minSwap {
			    public static int minSwaps(int[] arr, int k) {
		        int count = 0;
		        for (int val : arr) {
		            if (val <= k) count++;
		        }

		        int bad = 0;
		        for (int i = 0; i < count; i++) {
		            if (arr[i] > k) bad++;
		        }

		        int minSwaps = bad;
		        for (int i = count; i < arr.length; i++) {
		            if (arr[i - count] > k) bad--;
		            if (arr[i] > k) bad++;
		            minSwaps = Math.min(minSwaps, bad);
		        }

		        return minSwaps;
		    }

		    public static void main(String[] args) {
		        int[] arr = {2, 1, 5, 6, 3};
		        int k = 3;
		        System.out.println(minSwaps(arr, k)); // Output: 1
		    }
		}
