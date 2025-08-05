package arrayQues;
import java.util.*;
public class duplicateNum {
	
	public static int findDuplicate(int[] nums){
	    int[] nums1 = {1,3,4,2,2};
	    int slow = nums1[0];// slow may move one step at a time.
	    int fast = nums1[0];// fast may move two steps at a time.

	    do {
	        slow = nums1[slow];
	        fast = nums1[nums1[fast]];
	    } while (slow != fast);

	    slow = nums1[0];
	    while (slow != fast) {
	        slow = nums1[slow];
	        fast = nums1[fast];
	    }

	    return slow;
	}
	 public static void main(String[] args) {
		 int[] nums1 = {1,3,4,2,2};
		System.out.println("Find Duplicate :  " + findDuplicate(nums1));
	 }
}

