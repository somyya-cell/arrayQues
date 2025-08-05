package arrayQues;

import java.util.*;

public class findSumZero {

	public static boolean hasZeroSumSubarray(int[] arr) {
	    Set<Integer> seenSums = new HashSet<>();
	    int sum = 0;
	    for (int num : arr) {
	        sum += num;

	        if (sum == 0 || seenSums.contains(sum)) {
	            return true;
	        }
	        seenSums.add(sum);
	    }
	    return false;
	}
	public static void main(String[] args) {
		int[] arr = {4, 2, -3, 1, 6};
		 System.out.println("Zero subarray " + hasZeroSumSubarray(arr));
		}
}
